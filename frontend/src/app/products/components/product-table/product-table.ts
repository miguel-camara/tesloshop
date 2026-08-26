import { CurrencyPipe} from '@angular/common';
import { Component, input } from '@angular/core';
import { RouterLink } from '@angular/router';
import { ProductImage } from '@products/components/product-image/product-image';
import { Product } from '@products/interfaces/product.interface';

@Component({
  selector: 'product-table',
  imports: [RouterLink, ProductImage, CurrencyPipe],
  templateUrl: './product-table.html',
})
export class ProductTable {
  products = input.required<Product[]>();
}
