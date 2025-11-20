package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyBot extends TelegramLongPollingBot {
    Map<Integer, String> stateMap = new HashMap<>();

    Mybotservice mybotservice = new Mybotservice();

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();
            String username = update.getMessage().getChat().getFirstName();
            if (text.equals("/start")) {
                try {
                    execute(mybotservice.Start(chatId, username));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83C\uDF74 Menyu")) {
                try {
                    execute(mybotservice.Mainmenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDECD\uFE0F Olib ketish (Pickup)")) {
                try {
                    execute(mybotservice.Olibketish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("Xorazm Burger(2)")) {
                try {
                    execute(mybotservice.Burger90(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDD19 Asosiy menyu")) {
                try {
                    execute(mybotservice.Delivery(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("kichik Xorazm Burger")) {
                try {
                    execute(mybotservice.Burgerkichik(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("Katta xorazm Burger")) {
                try {
                    execute(mybotservice.Burgerkatta(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDD19 Ortga qaytish")) {
                try {
                    execute(mybotservice.Mainmenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCDE Aloqa")) {
                try {
                    execute(mybotservice.Aloqa(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCE8 Xabar yuborish")) {
                try {
                    execute(mybotservice.Xabaryuborish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("ℹ\uFE0F Biz haqimizda")) {
                try {
                    execute(mybotservice.Bizhaqimizda(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("⚙\uFE0F Sozlamalar")) {
                try {
                    execute(mybotservice.Sozlamalar(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDE9A Yetkazib berish")) {
                try {
                    execute(mybotservice.Delivery(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

        } else if (update.hasCallbackQuery()) {
            String data = update.getCallbackQuery().getData();
            Long chatId = update.getCallbackQuery().getMessage().getChatId();
            if (data.equals("PlusId")){
                stateMap.put(1, "Brinchi");
                try {
                    execute(mybotservice.Burgerkatta2(chatId));
                } catch (TelegramApiException e) {
                    e.printStackTrace();
                }
            }
        }
//    if(update.hasMessage() && update.getMessage().hasText()){
//        Long chatId = update.getMessage().getChatId();
//        try {
//            execute(mybotservice.Delivery(chatId));
//        } catch (TelegramApiException e) {
//            throw new RuntimeException(e);
//        }
//    }
//    if(update.hasMessage() && update.getMessage().hasText()){
//            Long chatId = update.getMessage().getChatId();
//            try {
//                execute(mybotservice.Olibketish(chatId));
//            } catch (TelegramApiException e) {
//                throw new RuntimeException(e);
//            }
//    }


        if (update.hasMessage() && update.getMessage().hasContact()) {
            Long chatId = update.getMessage().getChatId();
            try {
                execute(mybotservice.AfterStart(chatId));
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
        if (update.hasMessage() && update.getMessage().hasLocation()) {
            Long chatId = update.getMessage().getChatId();
            try {
                execute(mybotservice.Choosevariant(chatId));
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }


    @Override
    public String getBotUsername() {
        return "@Burger90bot";
    }

    @Override
    public String getBotToken() {
        return "8564826669:AAG_ZX47k42023K9ay8XEVYpkia9ip5e4YU";
    }
}
