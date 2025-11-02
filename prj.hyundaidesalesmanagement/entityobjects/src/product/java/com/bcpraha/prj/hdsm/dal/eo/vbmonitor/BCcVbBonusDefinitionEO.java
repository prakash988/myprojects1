package com.bcpraha.prj.hdsm.dal.eo.vbmonitor;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVbBonusDefinitionEO}
 * </p>
 * <p>
 * Description: EO mapping VB_BONUS_DEFINITION table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/13/2019 2:52 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.ENTITY_NAME)
public class BCcVbBonusDefinitionEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.ID_VB_BONUS_DEFINITION__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.ID_VB_JVZ_STUFE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.ID_VB_JVZ_STUFE__NULLABLE)
	private BCcVbJvzStufeEO jvzStufeEO;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.ID_VB_ERREICHUNG_STUFE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.ID_VB_ERREICHUNG_STUFE__NULLABLE)
	private BCcVbErreichungStufeEO vbErreichungStufeEO;

	@Nullable(BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.BONUS_PROZENT__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_BONUS_DEFINITION_ENTITY.BONUS_PROZENT__NAME)
	private BigDecimal bonusProzent;

	@Override
	protected Object getBusinessKey() {
		return id;
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @return the jvzStufeEO
	 */
	public BCcVbJvzStufeEO getJvzStufeEO() {
		return jvzStufeEO;
	}

	/**
	 * @return the vbErreichungStufeEO
	 */
	public BCcVbErreichungStufeEO getVbErreichungStufeEO() {
		return vbErreichungStufeEO;
	}

	/**
	 * @return the bonusProzent
	 */
	public BigDecimal getBonusProzent() {
		return bonusProzent;
	}

}
