package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCarTrophyEO}</p>
 * <p>Description: Car trophy EO</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 26.1.2011 22:23:23
 * @version $Rev: 2526 $
 *
 */
@Entity
@Table(name= BCcgMetadata.DSC_CAR_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name= BCcgMetadata.DSC_CAR_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcCarTrophyEO extends BCcTrophyEO {
	
}
