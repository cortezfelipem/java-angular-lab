import { CurrencyPipe } from '@angular/common';
import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { finalize } from 'rxjs';
import { Product } from '../../models';
import { ApiService } from '../../shared/api.service';

@Component({
  selector: 'app-products',
  standalone: true,
  imports: [ReactiveFormsModule, CurrencyPipe],
  templateUrl: './products.component.html',
})
export class ProductsComponent implements OnInit {
  private readonly api = inject(ApiService);
  private readonly fb = inject(FormBuilder);

  readonly products = signal<Product[]>([]);
  readonly loading = signal(false);
  readonly error = signal<string | null>(null);

  // computed e um valor derivado: se products mudar, inventoryValue recalcula.
  readonly inventoryValue = computed(() =>
    this.products().reduce((sum, product) => sum + product.price * product.stock, 0),
  );

  readonly form = this.fb.nonNullable.group({
    name: ['', Validators.required],
    price: [0, [Validators.required, Validators.min(0)]],
    stock: [0, [Validators.required, Validators.min(0)]],
  });

  ngOnInit() {
    this.load();
  }

  load() {
    this.loading.set(true);
    this.error.set(null);
    // HttpClient completa sozinho; finalize evita loading preso se a chamada der erro.
    this.api.getAll<Product>('products').pipe(finalize(() => this.loading.set(false))).subscribe({
      next: (products) => this.products.set(products),
      error: () => this.error.set('Nao foi possivel carregar produtos.'),
    });
  }

  submit() {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.api.create('products', this.form.getRawValue()).subscribe({
      next: (created) => {
        this.products.update((products) => [created as Product, ...products]);
        this.form.reset({ name: '', price: 0, stock: 0 });
      },
      error: () => this.error.set('Erro ao criar produto.'),
    });
  }
}
