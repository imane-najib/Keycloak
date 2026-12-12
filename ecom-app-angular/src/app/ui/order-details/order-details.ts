import {Component, OnInit} from '@angular/core';
import {ActivatedRoute} from '@angular/router';
import {HttpClient} from '@angular/common/http';

@Component({
  selector: 'app-order-details',
  standalone: false,
  templateUrl: './order-details.html',
  styleUrl: './order-details.css',
})
export class OrderDetails implements OnInit {
  orderId:string;
  orderDetails:any;
  constructor(private route:ActivatedRoute,private http:HttpClient) {
    this.orderId = this.route.snapshot.params['id'];
  }
    ngOnInit() {
      this.http.get("http://localhost:8088/api/orders/"+this.orderId).subscribe({
        next: order => {
          this.orderDetails = order;
          console.log(this.orderDetails);
        },
        error: error => {
          console.log(error);
        }
      })
    }

   getTotal(orderDetails: any) {
      let total:number = 0;
      // @ts-ignore
     orderDetails.productItems.forEach(pi=> {
        total += pi.price * pi.quantity;
      });
      return total;
  }
}
