Coupon & Discount Engine
It allows users to apply single or multiple coupons to an order while enforcing business rules, ensuring data consistency, and handling concurrent requests safely.

Tech Stack
- Java 17+
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok

API Endpoint
------------------------
Apply Coupons  -> POST /coupon/apply?orderId={orderId}

Request Body:
[
  "SAVE100",
  "SAVE10P"
]

Response:
{
  "orderId": 1,
  "totalAmount": 2000,
  "totalDiscount": 300,
  "finalAmount": 1700,
  "appliedCoupons": ["SAVE100", "SAVE10P"]
}

Key Concepts Used
--------------------------
Each discount type is implemented as a separate strategy:

FlatDiscountStrategy
PercentageDiscountStrategy
ConditionalDiscountStrategy