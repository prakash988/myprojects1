package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpHaendlerVertragIdEO}
 * </p>
 * <p>
 * Description: Embeddable ID EO for haendler vertrag
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 2019-09-23 16:41
 */
@Embeddable
public class BCcVExtImpHaendlerVertragIdEO extends BCcCommonEO implements Serializable {

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.SAP_NUMMER__NAME)
	private String sapNummer;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_ID__NAME)
	private Long vertragArtId;

	public BCcVExtImpHaendlerVertragIdEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return sapNummer + ";" + vertragArtId;
	}

	/**
	 * @return the sapNummer
	 */
	public String getSapNummer() {
		return sapNummer;
	}

	/**
	 * @return the vertragArtId
	 */
	public Long getVertragArtId() {
		return vertragArtId;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO)
			return true;
		if (!(aO instanceof BCcVExtImpHaendlerVertragIdEO))
			return false;
		BCcVExtImpHaendlerVertragIdEO that = (BCcVExtImpHaendlerVertragIdEO) aO;
		return Objects.equals(sapNummer, that.sapNummer) &&
				Objects.equals(vertragArtId, that.vertragArtId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(sapNummer, vertragArtId);
	}

}
