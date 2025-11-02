package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcReplicaTrophyStepEO}
 * </p>
 * <p>
 * Description: Replica trophy step EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 1:40 PM
 */
@Entity
@Table(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.SEQUENCE_NAME)
})
public class BCcReplicaTrophyStepEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.REPLICA_TROPHY_STEP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.REPLICA_TROPHY_STEP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.REPLICA_TROPHY_STEP_ID_NULLABLE, unique = true)
	private BCcDataId replicaTrophyStepId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.TROPHY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.TROPHY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.TROPHY_ID_NULLABLE)
	private BCcReplicaTrophyEO replicaTrophy;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Nullable(BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.POINTS_NULLABLE)
	@Column(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.POINTS_NULLABLE)
	private Integer points;

	@Nullable(BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.COINS_NULLABLE)
	@Column(name = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_STEP_ENTITY.COINS_NULLABLE)
	private Integer coins;

	/**
	 * Construct {@link BCcReplicaTrophyStepEO}
	 */
	public BCcReplicaTrophyStepEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getReplicaTrophyStepId();
	}

	/**
	 * @return the replicaTrophyStepId
	 */
	public BCcDataId getReplicaTrophyStepId() {
		return replicaTrophyStepId;
	}

	/**
	 * @return the replicaTrophy
	 */
	public BCcReplicaTrophyEO getReplicaTrophy() {
		return replicaTrophy;
	}

	/**
	 * @param aReplicaTrophy the replicaTrophy to set
	 */
	public void setReplicaTrophy(BCcReplicaTrophyEO aReplicaTrophy) {
		replicaTrophy = aReplicaTrophy;
	}

	/**
	 * @return the replicaTrophyId
	 */
	public BCcDataId getReplicaTrophyId() {
		if (replicaTrophy == null) {
			return null;
		}
		else {
			return replicaTrophy.getTrophyId();
		}
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		if (salesman == null) {
			return null;
		}
		else {
			return salesman.getSalesmanId();
		}
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @param aPoints the points to set
	 */
	public void setPoints(Integer aPoints) {
		points = aPoints;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @param aCoins the coins to set
	 */
	public void setCoins(Integer aCoins) {
		coins = aCoins;
	}
}
