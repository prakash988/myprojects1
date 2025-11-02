package com.bcpraha.prj.hdsm.dal.eo.planer;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVPlanerIndividuelleBestellungRegelnEO}
 * </p>
 * <p>
 * Description: View for planer bestellung individuelle regeln
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.03.2020 11:14:14
 */
@Entity
@Table(name = BCcgDbMetadata.V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN_ENTITY.ENTITY_NAME)
public class BCcVPlanerIndividuelleBestellungRegelnEO extends BCcCommonEO {


	@EmbeddedId
	private BCcVPlanerIndividuelleBestellungRegelnIdEO vPlanerIndividuelleBestellungRegelnPK;

	@Column(name = BCcgDbMetadata.V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN_ENTITY.LW_MAX_ALTER_IN_TAGEN__NAME)
	private Integer lwMaxAlterInTagen;

	@Column(name = BCcgDbMetadata.V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN_ENTITY.VFW_MAX_HALTEDAUER_IN_TAGEN__NAME)
	private Integer vfwMaxHaltedauerInTagen;

	
	/**
	 * Default constructor
	 */
	public BCcVPlanerIndividuelleBestellungRegelnEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return vPlanerIndividuelleBestellungRegelnPK;
	}

	/**
	 * @return the vPlanerIndividuelleBestellungRegelnPK
	 */
	public BCcVPlanerIndividuelleBestellungRegelnIdEO getvPlanerIndividuelleBestellungRegelnPK() {
		return vPlanerIndividuelleBestellungRegelnPK;
	}

	/**
	 * @return the lwMaxAlterInTagen
	 */
	public Integer getLwMaxAlterInTagen() {
		return lwMaxAlterInTagen;
	}

	/**
	 * @return the vfwMaxHaltedauerInTagen
	 */
	public Integer getVfwMaxHaltedauerInTagen() {
		return vfwMaxHaltedauerInTagen;
	}

}
