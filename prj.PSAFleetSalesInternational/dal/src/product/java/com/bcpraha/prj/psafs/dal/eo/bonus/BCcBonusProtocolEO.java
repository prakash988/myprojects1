package com.bcpraha.prj.psafs.dal.eo.bonus;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusProtocolEO}
 * </p>
 * <p>
 * Description: bonus protocol EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/27/2021 1:04 PM
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusProtocolEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_PROTOCOL_ID_NULLABLE, unique = true)
	private BCcDataId bonusProtocolId;

	@Nullable(BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_PROTOCOL_EO.BONUS_PROTOCOL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusProtocolEO> externalBonusProtocolCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcBonusProtocolEO}
	 */
	public BCcBonusProtocolEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusProtocolId();
	}

	/**
	 * @return bonus protocol id
	 */
	public BCcDataId getBonusProtocolId() {
		return bonusProtocolId;
	}

	/**
	 * @return bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return external bonus protocol collection
	 */
	public Collection<BCcExternalBonusProtocolEO> getExternalBonusProtocolCollection() {
		return externalBonusProtocolCollection;
	}
}
