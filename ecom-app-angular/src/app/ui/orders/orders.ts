import {Component, OnInit} from '@angular/core';
import {HttpClient} from '@angular/common/http';

@Component({
  selector: 'app-orders',
  standalone: false,
  templateUrl: './orders.html',
  styleUrl: './orders.css',
})
export class Orders implements OnInit{
  public orders:any
  constructor(private http: HttpClient) {

  }
    ngOnInit(): void {
        this.http.get("http://localhost:8088/api/orders").subscribe({
          next: orders => {
            console.log(orders);
            this.orders= orders;
          },
          error: error => {
             console.log(error);
          }
        })
    }

}
