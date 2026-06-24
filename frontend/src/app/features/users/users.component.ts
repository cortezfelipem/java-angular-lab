import { Component, OnInit, computed, effect, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { finalize } from 'rxjs';
import { ApiService } from '../../shared/api.service';
import { User } from '../../models';

@Component({
  selector: 'app-users',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './users.component.html',
})
export class UsersComponent implements OnInit {
  private readonly api = inject(ApiService);
  private readonly fb = inject(FormBuilder);

  readonly users = signal<User[]>([]);
  readonly loading = signal(false);
  readonly error = signal<string | null>(null);

  // signal guarda estado local e notifica a tela quando muda.
  // computed deriva estado de outros signals e recalcula automaticamente.
  readonly totalUsers = computed(() => this.users().length);

  readonly form = this.fb.nonNullable.group({
    name: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    role: this.fb.nonNullable.control<'CUSTOMER' | 'ADMIN'>('CUSTOMER'),
  });

  constructor() {
    // effect executa quando signals lidos dentro dele mudam.
    // Use para efeitos colaterais: log, localStorage, metricas. Evite regra de negocio pesada aqui.
    effect(() => console.debug(`Users loaded: ${this.totalUsers()}`));
  }

  ngOnInit() {
    this.load();
  }

  load() {
    this.loading.set(true);
    this.error.set(null);
    // HttpClient retorna Observable finito: emite a resposta e completa.
    // Por isso nao precisa unsubscribe/takeUntilDestroyed para este caso.
    // finalize roda tanto em sucesso quanto em erro; complete nao roda quando ha error.
    this.api.getAll<User>('users').pipe(finalize(() => this.loading.set(false))).subscribe({
      next: (users) => this.users.set(users),
      error: () => this.error.set('Nao foi possivel carregar usuarios. O backend esta rodando?'),
    });
  }

  submit() {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.api.create('users', this.form.getRawValue()).subscribe({
      next: (created) => {
        this.users.update((users) => [created as User, ...users]);
        this.form.reset({ name: '', email: '', role: 'CUSTOMER' });
      },
      error: () => this.error.set('Erro ao criar usuario. Confira validacoes e email duplicado.'),
    });
  }

  remove(id: string) {
    this.api.delete('users', id).subscribe({
      next: () => this.users.update((users) => users.filter((user) => user.id !== id)),
      error: () => this.error.set('Erro ao remover usuario.'),
    });
  }
}
