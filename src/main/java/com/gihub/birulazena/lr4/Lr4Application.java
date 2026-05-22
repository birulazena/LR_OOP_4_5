package com.gihub.birulazena.lr4;

import com.gihub.birulazena.lr4.controller.ShipmentController;
import com.gihub.birulazena.lr4.dto.request.CreateShipmentRequestDto;
import com.gihub.birulazena.lr4.dto.response.CreateShipmentResponseDto;
import com.gihub.birulazena.lr4.entity.transport.TransportType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.util.Map;

@SpringBootApplication
public class Lr4Application {

	@Autowired
	private ShipmentController shipmentController;

	public static void main(String[] args) {
		SpringApplication.run(Lr4Application.class, args);
	}

//	@EventListener(ApplicationReadyEvent.class)
//	public void start() {
//		System.out.println("=== ЗАПУСК ЛОГИСТИЧЕСКОЙ СИСТЕМЫ ===");
//
//		try {
//			CreateShipmentRequestDto request = new CreateShipmentRequestDto(
//					1200.5,
//					4L,
//					Map.of(
//							1L, 6,
//							2L, 3
//					)
//			);
//
//			CreateShipmentResponseDto response = shipmentController.createShipment(request);
//
//			System.out.println("\n--- ОТЧЕТ ПО ЗАКАЗУ ---");
//			System.out.println("ID Заказа: " + response.id());
//			System.out.println("Транспорт: " + response.transportName());
//			System.out.println("Расстояние: " + response.distance() + " км");
//			System.out.println("Время в пути: " + response.deliveryTime());
//			System.out.println("Итого к оплате: " + response.totalPrice() + " руб.");
//
//			System.out.println("\nДетализация груза:");
//			response.items().forEach(item ->
//					System.out.printf("- %s (ID: %d): %.2f кг | Цена: %.2f руб.%n",
//							item.cargoName(), item.cargoId(), item.weight(), item.totalItemPrice())
//			);
//			System.out.println("-----------------------");
//
//		} catch (Exception e) {
//			System.err.println("Ошибка при расчете: " + e.getMessage());
//		}
//	}
//
//	private void printResponse(CreateShipmentResponseDto dto) {
//		System.out.println("-----------------------------------------");
//		System.out.println("ЗАКАЗ №" + dto.id() + " УСПЕШНО СОЗДАН");
//		System.out.println("Транспорт: " + dto.transportName());
//		System.out.println("Дистанция: " + dto.distance() + " км");
//		System.out.println("Время в пути: " + dto.deliveryTime());
//		System.out.println("Итоговая стоимость: " + dto.totalPrice() + " руб.");
//		System.out.println("Состав груза:");
//		dto.items().forEach(item ->
//				System.out.println(" - " + item.cargoName() + ": " + item.weight() + " кг (цена позиции: " + item.totalItemPrice() + ")")
//		);
//		System.out.println("-----------------------------------------");
//	}

}
