package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnRFStichtagDistriktStatus;

/**
 * <p>
 * Title: {@link BCiForecastItemOTO}
 * </p>
 * <p>
 * Description: BCiForecastWertOTO - transerft object for data forecast overview - represent row
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.10.2020 9:54
 */
@PlTO
public interface BCiForecastItemOTO extends BCiOutputDataObject {

	/**
	 * @return Id Region, Distrikt, Haendler or VertriebKanale depending on the context
	 */
	Long getIdItem();

	/**
	 * @return Name Gesamt, Region, Distrikt, Haendler or VertriebKanale depending on the context
	 */
	String getName();

	/**
	 * @return line level (Gesamt, Region, Distrikt, Haendler or VertriebKanale)
	 */
	BCnForecastWertNodeTyp getForecastWertNodeTyp();

	/**
	 * @return mark node as leaf
	 */
	Boolean getLeaf();

	/**
	 * @return if node is expanded or not
	 */
	Boolean getExpanded();

	/**
	 * @return for line level Distrikt return his IDRFStichtagDistrikt
	 */
	Long getIdRFStichtagDistrikt();

	/**
	 * @return for line level Distrikt return his status
	 */
	BCnRFStichtagDistriktStatus getStatus();

	/**
	 * @return for line level Kanal return his tooltip
	 */
	String getTooltip();

	/**
	 * @return for line level Distrikt return his status text
	 */
	String getStatusText();

	/**
	 * @return DistriktZiel
	 */
	Integer getDistriktZiel();

	/**
	 * @return HaendlerZiel
	 */
	Integer getHaendlerZiel();

	/**
	 * @return HaendlerIst
	 */
	Long getHaendlerIst();

	/**
	 * @return list of model set with values for Gesamt, Region, Distrikt, Haendler depending on the context
	 * represent columns of modell set with values
	 */
	Map<Long, BCiForecastModellSetWertOTO> getModellSetWertValues();

	/**
	 * @return Total FC Vorig
	 */
	Integer getTotalFCVorig();

	/**
	 * @return AnteilKanale FC Vorig
	 */
	Double getAnteilKanaleFCVorig();

	/**
	 * @return Veraenderung FC Vorig vs FC Aktuell
	 */
	Integer getVeraenderungFCVorigVsFCAktuell();

	/**
	 * @return Total
	 */
	Integer getTotal();

	/**
	 * @return AnteilKanale
	 */
	Double getAnteilKanale();

	/**
	 * @return ZielErreichung
	 */
	Double getZielErreichung();

	/**
	 * @return DiffHaendlerZiel
	 */
	Integer getDiffHaendlerZiel();


	/**
	 * @return ZielErreichung
	 */
	Double getZielErreichungDistriktZiel();

	/**
	 * @return DiffHaendlerZiel
	 */
	Integer getDiffDistriktZiel();


	/**
	 * @return ZielErreichung
	 */
	Double getZielErreichung80Perc();

	/**
	 * @return DiffHaendlerZiel
	 */
	Integer getDiffHaendlerZiel80Perc();


	/**
	 * @return children
	 */
	List<BCiForecastItemOTO> getChildren();
}
