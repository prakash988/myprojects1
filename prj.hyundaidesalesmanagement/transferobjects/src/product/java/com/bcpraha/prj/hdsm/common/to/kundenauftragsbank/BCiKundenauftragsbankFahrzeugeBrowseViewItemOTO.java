package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2022 9:10
 */

@PlTO
@BlTO
public interface BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO extends BCiOutputDataObject {

	String getHauptHdlNr();

	String getDistrikt();

	String getFgn();

	String getHdlNr();

	String getHdlName();

	String getBestellNr();

	String getFscCode();

	String getModell();

	String getModellbezeichnung();

	String getFarbe();

	String getEndkundenName();

	Date getKdVertragsdatum();

	String getKdVertragsart();

	String getZulassungHdlNr();

	Date getGeplantesErstzulassungsdatum();

	String getProduktionsstatus();

	String getZulassungstyp();

	Date getFakturiertAm();

	Date getAnkunftHdlAm();

	Integer getStandtageSeitFakturierung();

	Date getZulassungDatum();

	Date getZulassungErfasstAm();

	Integer getStandtageSeitLieferung();
}
