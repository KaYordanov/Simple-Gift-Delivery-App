REST API за управление на подаръци, елфи и доставки.  
Технологии:
Java 23
Spring Web
Maven
Hibernate
Spring Boot
Spring Data JPA
MySQL


API-то е достъпно на -> http://localhost:8080


Controllers:
GiftController
ElfController
DeliveryController

Entities:
Gift
Elf
Delivery

DTOs:
Elf request and resposne dtos
Gift request and response dtos
Dilivery request and response dtos

Services:
GiftService
ElfService
DeliveryService

Repositories:
GiftRepo
ElfRepo
DeliveryRepo

Проектът разполага с централизиран exception handling, използващ и custom exceptions


Gift api:
Create gift -> POST /api/gifts
{
  "name": "",
  "category": "",
  "targetAge": ,
  "isWrapped": 
}

Get all gifts -> GET /api/gifts  |  GET /api/gifts?

Поддържани query параметри:
status
category
wrapped
page, size
sort → createdAt, name

Search Gifts -> GET /api/gifts/search?query=

Get Gift by ID -> GET /api/gifts/{id}

Update Gift -> PUT /api/gifts/{id}

Wrap Gift -> PATCH /api/gifts/{id}/wrap

Delete Gift -> DELETE /api/gifts/{id}


Elf api:
Create Elf -> POST /api/elves
{
  "name": "",
  "skillLevel": ""
}

Get All Elves -> GET /api/elves

Get Elf by ID -> GET /api/elves/{id}

Delete Elf -> DELETE /api/elves/{id}

Assign a gift to an elf -> POST /api/elves/{elfId}/assign/{giftId}


Delivery api:
Create Delivery -> POST /api/deliveries
{
  "address": "",
  "recipientName": "",
  "giftIds": []
}

Get Deliveries (филтрация по status и recipientName (contains, case-insensitive)) -> GET /api/deliveries

Update Delivery Status -> PATCH /api/deliveries/{id}/status
{
  "deliveryStatus": ""
}









