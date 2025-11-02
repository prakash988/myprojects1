package com.bcpraha.prj.hdsm.dal.eo.jvz;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpHaendlerMvzIdEO}
 * </p>
 * <p>
 * Description: Composite key for {@link BCcVExtImpHaendlerMvzEO}
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/9/2019 1:16 PM
 */
@Embeddable
public class BCcVExtImpHaendlerMvzIdEO extends BCcCommonEO implements Serializable {

	private static final long serialVersionUID = -3618230169362464453L;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.HAENDLER_NUMMER__NAME)
	private String  haendlerNummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.MONAT__NAME)
	private Integer monat;

	public BCcVExtImpHaendlerMvzIdEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return jahr + ";" + monat + ";" + haendlerNummer;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @return the monat
	 */
	public Integer getMonat() {
		return monat;
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject)
			return true;
		if (!(aObject instanceof BCcVExtImpHaendlerMvzIdEO))
			return false;
		BCcVExtImpHaendlerMvzIdEO that = (BCcVExtImpHaendlerMvzIdEO) aObject;
		return Objects.equals(getJahr(), that.getJahr()) &&
				Objects.equals(getMonat(), that.getMonat()) &&
				Objects.equals(getHaendlerNummer(), that.getHaendlerNummer());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getJahr(), getMonat(), getHaendlerNummer());
	}
}
