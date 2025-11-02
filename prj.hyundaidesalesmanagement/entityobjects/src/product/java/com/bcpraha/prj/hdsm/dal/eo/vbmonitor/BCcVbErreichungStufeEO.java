package com.bcpraha.prj.hdsm.dal.eo.vbmonitor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.vbmonitor.BCnVbMonitorPeriodType;
import com.bcpraha.prj.hdsm.dal.common.vbmonitor.BCcVbmonitorPeriodType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVbErreichungStufeEO}
 * </p>
 * <p>
 * Description: EO mapping table VB_ERREICHUNG_STUFE
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/13/2019 2:42 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.ENTITY_NAME)
public class BCcVbErreichungStufeEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.ID_VB_ERREICHUNG_STUFE__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.ID_VB_JAHR__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.ID_VB_JAHR__NULLABLE)
	private BCcVbJahrEO vbJahr;

	@Size(max = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.NAME__LENGTH)
	@Nullable(BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.NAME__NAME)
	private String name;

	@Nullable(BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.PROZENT_VON_INKLUSIVE__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.PROZENT_VON_INKLUSIVE__NAME)
	private BigDecimal prozentVonInklusive;

	@Nullable(BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.PROZENT_BIS_EXKLUSIVE__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.PROZENT_BIS_EXKLUSIVE__NAME)
	private BigDecimal prozentBisExklusive;

	@Nullable(BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.SORTIERUNG_INDEX__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.SORTIERUNG_INDEX__NAME)
	private Integer sortierungIndex;

	@OneToMany(mappedBy = BCcgEOMetadata.VB_BONUS_DEFINITION_EO.VB_ERREICHUNG_STUFE_EO, cascade = javax.persistence.CascadeType.ALL)
	@Cascade({
			CascadeType.ALL
	})
	private List<BCcVbBonusDefinitionEO> bonusDefinitionList = new ArrayList<>();

	@Type(type = BCcVbmonitorPeriodType.PATH)
	@Nullable(value = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.VB_ERREICHUNG_STUFE_ENTITY.TYP__NAME)
	private BCnVbMonitorPeriodType typ;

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
	 * @return the vbJahr
	 */
	public BCcVbJahrEO getVbJahr() {
		return vbJahr;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @return the prozentVonInklusive
	 */
	public BigDecimal getProzentVonInklusive() {
		return prozentVonInklusive;
	}

	/**
	 * @return the prozentBisExklusive
	 */
	public BigDecimal getProzentBisExklusive() {
		return prozentBisExklusive;
	}

	/**
	 * @return the sortierungIndex
	 */
	public Integer getSortierungIndex() {
		return sortierungIndex;
	}

	/**
	 * @return the bonusDefinitionList
	 */
	public List<BCcVbBonusDefinitionEO> getBonusDefinitionList() {
		return bonusDefinitionList;
	}

	/**
	 * @return the typ
	 */
	public BCnVbMonitorPeriodType getTyp() {
		return typ;
	}

}
