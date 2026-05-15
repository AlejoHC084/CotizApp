package com.example.cotizapp.core.utils

import android.content.Context
import android.os.Environment
import com.example.cotizapp.presentation.quotations.model.CartItem
import com.itextpdf.text.Document
import com.itextpdf.text.Font
import com.itextpdf.text.Paragraph
import com.itextpdf.text.Phrase
import com.itextpdf.text.pdf.PdfPCell
import com.itextpdf.text.pdf.PdfPTable
import com.itextpdf.text.pdf.PdfWriter
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {

    fun generateQuotationPdf(

        context: Context,

        cart: List<CartItem>,

        total: Double
    ): File {

        val file = File(

            context.getExternalFilesDir(
                Environment.DIRECTORY_DOCUMENTS
            ),

            "cotizacion_${System.currentTimeMillis()}.pdf"
        )

        val document =
            Document()

        PdfWriter.getInstance(

            document,

            FileOutputStream(file)
        )

        document.open()

        val titleFont =
            Font(
                Font.FontFamily.HELVETICA,
                22f,
                Font.BOLD
            )

        val normalFont =
            Font(
                Font.FontFamily.HELVETICA,
                14f
            )

        document.add(

            Paragraph(
                "COTIZACIÓN",
                titleFont
            )
        )

        document.add(
            Paragraph(" ")
        )

        val table =
            PdfPTable(4)

        table.widthPercentage = 100f

        table.addCell("Producto")
        table.addCell("Cantidad")
        table.addCell("Precio")
        table.addCell("Subtotal")

        cart.forEach { item ->

            table.addCell(
                item.item.title
            )

            table.addCell(
                item.quantity.toString()
            )

            table.addCell(
                "$ ${item.item.price}"
            )

            table.addCell(

                "$ ${
                    item.item.price *
                            item.quantity
                }"
            )
        }

        document.add(table)

        document.add(
            Paragraph(" ")
        )

        document.add(

            Paragraph(

                "TOTAL: $ $total",

                normalFont
            )
        )

        document.close()

        return file
    }
}