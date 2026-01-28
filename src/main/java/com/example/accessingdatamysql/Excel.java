package com.example.accessingdatamysql;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.dhatim.fastexcel.reader.Sheet;

public class Excel {

	public static void main(String[] args) throws Exception {

		System.out.println(readExcel(args[0]));

	}

	private static Map<Integer, List<String>> readExcel(String fileLocation) throws IOException {
		Map<Integer, List<String>> data = new HashMap<Integer, List<String>>();

		try (FileInputStream file = new FileInputStream(fileLocation);
				ReadableWorkbook wb = new ReadableWorkbook(file)) {
			Sheet sheet = wb.getFirstSheet();

			for (Row row : sheet.read()) {
				// System.out.println(row);

				/*row.forEach(c -> {
					System.out.print(c.getValue() + " ");

				}
				);*/
				row.getRowNum();
				
				if (row.getRowNum() == 1) {
					
					continue;
				}
				System.out.println(row.getRowNum());
				row.getCell(0);
				
				System.out.println("1st column : " + row.getCell(0).getRawValue());
				System.out.println();
			}
			sheet = null;

		}

		return data;
	}
}
