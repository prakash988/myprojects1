package com.bcpraha.prj.hdsm.dal.eo.planer;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVPlanerIndividuelleBestellungRegelnIdEO}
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
@Embeddable
public class BCcVPlanerIndividuelleBestellungRegelnIdEO extends BCcCommonEO implements Serializable {

	@Column(name = BCcgDbMetadata.V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN_ENTITY.ID_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN__NAME)
	private Long idPlanerIndividuelleBestellungRegeln;

	@Column(name = BCcgDbMetadata.V_PLANER_INDIVIDUELLE_BESTELLUNG_REGELN_ENTITY.ID_BESTELLUNG__NAME)
	private Long idBestellung;


	/**
	 * Default constructor
	 */
	public BCcVPlanerIndividuelleBestellungRegelnIdEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return idPlanerIndividuelleBestellungRegeln + ";" + idBestellung;
	}

	/**
	 * @return the idPlanerIndividuelleBestellungRegeln
	 */
	public Long getIdPlanerIndividuelleBestellungRegeln() {
		return idPlanerIndividuelleBestellungRegeln;
	}

	/**
	 * @return the idBestellung
	 */
	public Long getIdBestellung() {
		return idBestellung;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO) return true;
		if (aO == null || getClass() != aO.getClass()) return false;
		if (!super.equals(aO)) return false;
		BCcVPlanerIndividuelleBestellungRegelnIdEO that = (BCcVPlanerIndividuelleBestellungRegelnIdEO) aO;
		return Objects.equals(idPlanerIndividuelleBestellungRegeln, that.idPlanerIndividuelleBestellungRegeln) &&
				Objects.equals(idBestellung, that.idBestellung);
	}

	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(), idPlanerIndividuelleBestellungRegeln, idBestellung);
	}
}
