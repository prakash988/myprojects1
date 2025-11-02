package com.bcpraha.prj.psafs.bl.core.extsys.essor.payment;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiEssorPayment}
 * </p>
 * <p>
 * Description: ESSOR car bonus application data container
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 4. 4. 2014 9:06:17
 */
@CSVContainer(delimiter = ';')
public interface BCiEssorPayment {

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "NumRef")
	String getNumRef();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Client")
	String getClient();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Nature")
	String getNature();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TypeOper")
	String getTypeOper();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TypeLiv")
	String getTypeLiv();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "CodeOper")
	String getCodeOper();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "LibOper")
	String getLibOper();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Vin")
	String getVin();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "CodeGSCE")
	String getCodeGSCE();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "CodeComp")
	String getCodeComp();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "CodeLot")
	String getCodeLot();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Version")
	String getVersion();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateValP", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateValP();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateDGarV", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateDGarV();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateLiv", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateLiv();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateImmat", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateImmat();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "IndDeCr")
	String getIndDeCr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Montant")
	BigDecimal getMontant();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateOper", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateOper();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TypeRegl")
	String getTypeRegl();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "NumImmat")
	String getNumImmat();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "NumFacture")
	String getNumFacture();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateFact", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateFact();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "NumAction")
	String getNumAction();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Filler15")
	String getFiller15();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "TagesDat", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getTagesDat();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "DateDGar", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getDateDGar();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "RechNr")
	String getRechNr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "KndNetto")
	BigDecimal getKndNetto();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Typutil")
	String getTyputil();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "BelegNr")
	String getBelegNr();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "Filler46")
	String getFiller46();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "erstellt", metadata = {
			"dd.MM.yyyy HH:mm:ss", "yyyy-MM-dd HH:mm:ss"
	})
	Date getErstellt();

}