package com.bcpraha.prj.sdsc.dal.eo.competition;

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
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionOverviewType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionOverviewTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCompetitionOverviewEO}</p>
 * <p>Description: Lottery draw EO</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1840 $
 * @date 11.9.2012 10:02:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.SEQUENCE_NAME)
})
public class BCcCompetitionOverviewEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_ID_NULLABLE, unique = true)
	private BCcDataId competitionOverviewId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_ID_NULLABLE)
	private BCcCompetitionEO competition;

	@Column(name = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_VIEW_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_VIEW_TYPE_NULLABLE, length = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_NAME_LENGTH)
	@Type(type = BCcCompetitionOverviewTypeEnumUserType.PATH)
	private BCnCompetitionOverviewType competitionOverviewType;

	@Column(name = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_NAME_NULLABLE, length = BCcgMetadata.DSC_COMPETITION_SHORTCUT_ENTITY.COMPETITION_SHORTCUT_NAME_LENGTH)
	private String competitionOverviewName;

	/**
	 * Constructs {@link BCcCompetitionOverviewEO}
	 */
	public BCcCompetitionOverviewEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCompetitionOverviewId();
	}

	/**
	 * @return the competitionOverviewId
	 */
	public BCcDataId getCompetitionOverviewId() {
		return competitionOverviewId;
	}

	/**
	 * @return the competition
	 */
	public BCcCompetitionEO getCompetition() {
		return competition;
	}

	/**
	 * @param aCompetition the competition to set
	 */
	public void setCompetition(BCcCompetitionEO aCompetition) {
		competition = aCompetition;
	}

	/**
	 * @return the competitionOverviewType
	 */
	public BCnCompetitionOverviewType getCompetitionOverviewType() {
		return competitionOverviewType;
	}

	/**
	 * @param aCompetitionOverviewType the competitionOverviewType to set
	 */
	public void setCompetitionOverviewType(BCnCompetitionOverviewType aCompetitionOverviewType) {
		competitionOverviewType = aCompetitionOverviewType;
	}

	/**
	 * @return the competitionOverviewName
	 */
	public String getCompetitionOverviewName() {
		return competitionOverviewName;
	}

	/**
	 * @param aCompetitionOverviewName the competitionOverviewName to set
	 */
	public void setCompetitionOverviewName(String aCompetitionOverviewName) {
		competitionOverviewName = aCompetitionOverviewName;
	}

}
