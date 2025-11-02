package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiPlanerModellBestellungOTO}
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
 * @date 18.03.2022 11:53
 */
@BlTO
public interface BCiPlanerModellBestellungOTO extends BCiOutputDataObject  {

	Long getIdBestellung();

	Long getIdModellSet();

	String getModellName();

	String getModellBezeichnung();

	String getFgn();

	String getBestellungNummer();

	Long getIdHaendler();

	String getHaendlerNummer();

	Long getIdHaendlerAlsHaupt();

	Date getDatumVon();

	Date getDatumBis();

	Integer getKarenzzeitInTagen();
}
