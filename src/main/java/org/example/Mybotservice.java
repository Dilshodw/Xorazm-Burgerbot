package org.example;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.io.File;
import java.security.Key;
import java.util.ArrayList;
import java.util.List;

public class Mybotservice {
    public SendMessage Start(Long chatId, String name) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Salom" + name + "Xorazm burger botiga xush kelibsiz!\n");
        sendMessage.setText("\uD83D\uDCF1 Iltimos, telefon raqamingizni yuboring yoki tugmadan foydalaning.");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCF1 Telefon raqamni yuborish");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }

    public SendMessage AfterStart(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Telefon raqamingiz qabul qilindi ✅\n" + "\uD83D\uDCCD Endi manzilingizni yuboring (location tugmasini bosib).");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCCD  Joylashunvni yuborish");
        button.setRequestLocation(true);
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;

    }

    public SendMessage Choosevariant(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83D\uDCCD Joylashuvingiz qabul qilindi ✅\n" +
                "Manzil: Yangi Sergeli ko'chasi, Sergeli 8A dahasi, Sergeli tumani, Toshkent shahri, 100000, Oʻzbekiston" + "Qanday buyurtma berishni xoxlaysiz?\n" +
                "\n" +
                "\uD83D\uDE9A Yetkazib berish — manzilingizga yetkazib beramiz.\n" +
                "\uD83D\uDECD\uFE0F Olib ketish — siz o'zingiz kelib olasiz.");


        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDE9A Yetkazib berish");
        row.add(button);
        rowList.add(row);

        KeyboardRow row2 = new KeyboardRow();

        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83D\uDECD\uFE0F Olib ketish (Pickup)");
        row2.add(button2);
        rowList.add(row2);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;

    }

    public SendMessage Olibketish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83D\uDE9A Siz Yetkazib berish turini tanladingiz." + "\uD83D\uDED2 Asosiy Menyu\n" +
                "Marhamat, buyurtma berishingiz mumkin!");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83C\uDF74 Menyu");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDCCB Buyurmalarim");
        row.add(button1);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83D\uDCE5 Savat");
        row2.add(button2);
        rowList.add(row2);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button3 = new KeyboardButton();
        button3.setText("\uD83D\uDCDE Aloqa");
        row3.add(button3);
        rowList.add(row3);

        KeyboardButton button32 = new KeyboardButton();
        button32.setText("\uD83D\uDCE8 Xabar yuborish");
        row3.add(button32);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("⚙\uFE0F Sozlamalar");
        row4.add(button4);
        rowList.add(row4);

        KeyboardButton button42 = new KeyboardButton();
        button42.setText("ℹ\uFE0F Biz haqimizda");
        row4.add(button42);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;

    }

    public SendMessage Xabaryuborish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Xabar yuborish bo'limi xozircha mavjud emas. Iltimos keyinroq urinib koring");

        return sendMessage;
    }

    public SendMessage Bizhaqimizda(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Biz haqimizda:\n" +
                "\n" +
                "Kompaniyamizning birinchi filiali 2010 yilda ochilgan bo'lib, shu kungacha muvaffaqiyatli faoliyat yuritib kelmoqdamiz.\n" +
                "\n" +
                "Ammo bir nechta sabab larga kora biz yani eski mazzi burger orada 4 yil ishlamadi va yana qaytdik.\n");

        return sendMessage;
    }

    public SendMessage Delivery(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83D\uDE9A Siz Yetkazib berish turini tanladingiz." + "\uD83D\uDED2 Asosiy Menyu\n" +
                "Marhamat, buyurtma berishingiz mumkin!");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83C\uDF74 Menyu");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDCCB Buyurmalarim");
        row.add(button1);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83D\uDCE5 Savat");
        row2.add(button2);
        rowList.add(row2);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button3 = new KeyboardButton();
        button3.setText("\uD83D\uDCDE Aloqa");
        row3.add(button3);
        rowList.add(row3);

        KeyboardButton button32 = new KeyboardButton();
        button32.setText("\uD83D\uDCE8 Xabar yuborish");
        row3.add(button32);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("⚙\uFE0F Sozlamalar");
        row4.add(button4);
        rowList.add(row4);

        KeyboardButton button42 = new KeyboardButton();
        button42.setText("ℹ\uFE0F Biz haqimizda");
        row4.add(button42);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;

    }

    public SendMessage Mainmenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83D\uDED2 Asosiy Menyu");


        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDD19 Asosiy menyu");
        row.add(button);
        rowList.add(row);

        KeyboardButton button12 = new KeyboardButton();
        button12.setText("Xorazm Burger(2)");
        row.add(button12);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("Lavash(2)");
        row2.add(button2);
        rowList.add(row2);

        KeyboardButton button22 = new KeyboardButton();
        button22.setText("Xaggi(2)");
        row2.add(button22);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button3 = new KeyboardButton();
        button3.setText("Burger(2)");
        row3.add(button3);
        rowList.add(row3);

        KeyboardButton button32 = new KeyboardButton();
        button32.setText("Hot-Dog(2)");
        row3.add(button32);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("Fri");
        row4.add(button4);
        rowList.add(row4);

        KeyboardButton button42 = new KeyboardButton();
        button42.setText("Salat");
        row4.add(button42);

        KeyboardRow row5 = new KeyboardRow();
        KeyboardButton button5 = new KeyboardButton();
        button5.setText("Paxlava");
        row5.add(button5);
        rowList.add(row5);

        KeyboardButton button52 = new KeyboardButton();
        button52.setText("Souslar(6)");
        row5.add(button52);

        KeyboardRow row6 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("Ichimliklar(8)");
        row6.add(button6);
        rowList.add(row6);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;
    }

    public SendMessage Aloqa(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83D\uDCDE Aloqa ma'lumotlari:\n" +
                "\n" +
                "Call-markaz:  +998(88) 858 27 67\n" +
                "\n" +
                "Yetkazib berish:\n" +
                "Toshkent: +998 71-203-12-12\n" +
                "Xozircha filiallarimiz faqat toshkentda");

        return sendMessage;
    }

    public SendMessage Sozlamalar(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Sozlamalar bo'limi hozircha ishlab chiqilmoqda. Tez orada yangilanishlar kutilmoqda.");

        return sendMessage;
    }

    public SendMessage Burger90(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Xorazm burger ni turini tanlang:");


        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDD19 Ortga qaytish");
        row.add(button);
        rowList.add(row);

        KeyboardButton button12 = new KeyboardButton();
        button12.setText("\uD83D\uDCE5 Savat");
        row.add(button12);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("kichik Xorazm Burger");
        row2.add(button2);
        rowList.add(row2);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button3 = new KeyboardButton();
        button3.setText("Katta xorazm Burger");
        row3.add(button3);
        rowList.add(row3);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);

        return sendMessage;

    }

    public SendPhoto Burgerkatta(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/xorazmburgerbotbot/2"));
        sendPhoto.setCaption("Siz Xorazm Burgerni kattasini tanladingiz");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowlist = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton btn1 = new InlineKeyboardButton();
        btn1.setText("Xorazm Burger Katta - 44,000 so'm");
        btn1.setCallbackData("XorazmBurgerkattaId");
        row1.add(btn1);
        rowlist.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn2 = new InlineKeyboardButton();
        btn2.setText("-");
        btn2.setCallbackData("MinusId");

        row2.add(btn2);
        rowlist.add(row2);

        InlineKeyboardButton btn23 = new InlineKeyboardButton();
        btn23.setText("0");
        btn23.setCallbackData("0Id");
        row2.add(btn23);

        InlineKeyboardButton btn24 = new InlineKeyboardButton();
        btn24.setText("+");
        btn24.setCallbackData("PlusId");
        row2.add(btn24);

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn3 = new InlineKeyboardButton();
        btn3.setText("Savatga qoshish");
        btn3.setCallbackData("SavatgaQoshishId");
        row3.add(btn3);
        rowlist.add(row3);


        inlineKeyboardMarkup.setKeyboard(rowlist);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    public SendPhoto Burgerkatta2(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/xorazmburgerbotbot/2"));
        sendPhoto.setCaption("Siz Xorazm Burgerni kattasini tanladingiz");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowlist = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton btn1 = new InlineKeyboardButton();
        btn1.setText("Xorazm Burger Katta - 44,000 so'm");
        btn1.setCallbackData("XorazmBurgerkattaId");
        row1.add(btn1);
        rowlist.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn2 = new InlineKeyboardButton();
        btn2.setText("-");
        btn2.setCallbackData("MinusId");

        row2.add(btn2);
        rowlist.add(row2);

        InlineKeyboardButton btn23 = new InlineKeyboardButton();
        btn23.setText("0");
        btn23.setCallbackData("0Id");
        row2.add(btn23);

        InlineKeyboardButton btn24 = new InlineKeyboardButton();
        btn24.setText("+");
        btn24.setCallbackData("PlusId");
        row2.add(btn24);

        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn3 = new InlineKeyboardButton();
        btn3.setText("Savatga qoshish");
        btn3.setCallbackData("SavatgaQoshishId");
        row3.add(btn3);
        rowlist.add(row3);


        inlineKeyboardMarkup.setKeyboard(rowlist);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }

    public SendPhoto Burgerkichik(Long chatId) {
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("https://t.me/xorazmburgerbotbot/4"));
        sendPhoto.setCaption("Siz Xorazm Burgerni kichikini tanladingiz");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowlist = new ArrayList<>();

        List<InlineKeyboardButton> row1 = new ArrayList<>();
        InlineKeyboardButton btn1 = new InlineKeyboardButton();
        btn1.setText("Xorazm Burger kichik - 22,000 so'm");
        btn1.setCallbackData("XorazmBurgerkichikId");
        row1.add(btn1);
        rowlist.add(row1);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn2 = new InlineKeyboardButton();
        btn2.setText("-");
        btn2.setCallbackData("MinuskichikId");

        row2.add(btn2);
        rowlist.add(row2);

        InlineKeyboardButton btn23 = new InlineKeyboardButton();
        btn23.setText("0");
        btn23.setCallbackData("0KichikId");
        row2.add(btn23);

        InlineKeyboardButton btn24 = new InlineKeyboardButton();
        btn24.setText("+");
        btn24.setCallbackData("PlusKichikId");
        row2.add(btn24);


        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn3 = new InlineKeyboardButton();
        btn3.setText("Savatga qoshish");
        btn3.setCallbackData("SavatgaQoshish90kichikId");
        row3.add(btn3);
        rowlist.add(row3);


        inlineKeyboardMarkup.setKeyboard(rowlist);
        sendPhoto.setReplyMarkup(inlineKeyboardMarkup);
        return sendPhoto;
    }


}
