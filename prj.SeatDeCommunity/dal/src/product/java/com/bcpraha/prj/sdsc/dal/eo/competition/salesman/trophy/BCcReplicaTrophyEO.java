package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcReplicaTrophyEO}
 * </p>
 * <p>
 * Description: Replica trophy EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 1:24 PM
 */
@Entity
@Table(name = BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcReplicaTrophyEO extends BCcTrophyEO {

	@Nullable(BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.REPLICATE_POINTS_NULLABLE)
	@Column(name = BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.REPLICATE_POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.REPLICATE_POINTS_NULLABLE)
	private boolean replicatePoints;

	@Nullable(BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.REPLICATE_COINS_NULLABLE)
	@Column(name = BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.REPLICATE_COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_REPLICA_TROPHY_ENTITY.REPLICATE_COINS_NULLABLE)
	private boolean replicateCoins;

	/**
	 * @return the replicatePoints
	 */
	public boolean isReplicatePoints() {
		return replicatePoints;
	}

	/**
	 * @param aReplicatePoints the replicatePoints to set
	 */
	public void setReplicatePoints(boolean aReplicatePoints) {
		replicatePoints = aReplicatePoints;
	}

	/**
	 * @return the replicateCoins
	 */
	public boolean isReplicateCoins() {
		return replicateCoins;
	}

	/**
	 * @param aReplicateCoins the replicateCoins to set
	 */
	public void setReplicateCoins(boolean aReplicateCoins) {
		replicateCoins = aReplicateCoins;
	}
}
