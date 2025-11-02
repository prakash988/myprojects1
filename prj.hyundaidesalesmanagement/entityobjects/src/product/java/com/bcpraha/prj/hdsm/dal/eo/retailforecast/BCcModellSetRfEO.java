package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetRfEO}
 * </p>
 * <p>
 * Description: BCcModellSetRfEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 12/3/2020 8:16 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_RF_ENTITY.ENTITY_NAME)
public class BCcModellSetRfEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@Column(name = BCcgDbMetadata.MODELL_SET_RF_ENTITY.ID_MODELL_SET__NAME, unique = true)
	private Long idModellSet;

	@Nullable(BCcgDbMetadata.MODELL_SET_RF_ENTITY.IST_OTHERS__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_RF_ENTITY.IST_OTHERS__NAME)
	private Boolean istOthers;

	/**
	 * Default constructor
	 */
	public BCcModellSetRfEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdModellSet();
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @param aIdModellSet the idModellSet
	 */
	public void setIdModellSet(Long aIdModellSet) {
		idModellSet = aIdModellSet;
	}

	/**
	 * @return the istOthers
	 */
	public Boolean getIstOthers() {
		return istOthers;
	}

	/**
	 * @param aIstOthers the istOthers
	 */
	public void setIstOthers(Boolean aIstOthers) {
		istOthers = aIstOthers;
	}
}
