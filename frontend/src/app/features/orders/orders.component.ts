import { CurrencyPipe, DatePipe } from '@angular/common';
import { Component, OnInit, computed, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { finalize } from 'rxjs';
import { Order, PaymentMethod } from '../../models';
import { ApiService } from '../../shared/api.service';

@Component({
  selector: 'app-orders',
  standalone: true,
  imports: [ReactiveFormsModule, CurrencyPipe, DatePipe],
  templateUrl: './orders.component.html',
})
export class OrdersComponent implements OnInit {
  private readonly api = inject(ApiService);
  private readonly fb = inject(FormBuilder);

  readonly orders = signal<Order[]>([]);
  readonly loading = signal(false);
  readonly error = signal<string | null>(null);

  // signal guarda a lista; computed calcula uma leitura pronta para o template.
  readonly totalRevenue = computed(() => this.orders().reduce((sum, order) => sum + order.total, 0));

  readonly form = this.fb.nonNullable.group({
    userId: ['', Validators.required],
    productId: ['', Validators.required],
    quantity: [1, [Validators.required, Validators.min(1)]],
    paymentMethod: this.fb.nonNullable.control<PaymentMethod>('PIX'),
  });

  ngOnInit() {
    this.load();
  }

  load() {
    this.loading.set(true);
    this.error.set(null);
    // subscribe com objeto deixa claro o papel de next/error.
    // complete existe, mas para desligar loading finalize e mais seguro.
    this.api.getAll<Order>('orders').pipe(finalize(() => this.loading.set(false))).subscribe({
      next: (orders) => this.orders.set(orders),
      error: () => this.error.set('Nao foi possivel carregar pedidos.'),
    });
  }

  submit() {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const value = this.form.getRawValue();
    const body = {
      userId: value.userId,
      paymentMethod: value.paymentMethod,
      items: [{ productId: value.productId, quantity: value.quantity }],
    };

    this.api.create<typeof body, Order>('orders', body).subscribe({
      next: (created) => {
        this.orders.update((orders) => [created, ...orders]);
        this.form.reset({ userId: '', productId: '', quantity: 1, paymentMethod: 'PIX' });
      },
      error: () => this.error.set('Erro ao criar pedido. Confira IDs e estoque.'),
    });
  }
}
