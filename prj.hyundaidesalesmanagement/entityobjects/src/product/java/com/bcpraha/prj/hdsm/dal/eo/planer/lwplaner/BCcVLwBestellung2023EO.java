package com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVLwBestellung2023EO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 21.12.2022 9:07
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_LW_BESTELLUNG_2023_ENTITY.ENTITY_NAME)
public class BCcVLwBestellung2023EO extends BCcAbstractPlanerBestellungEO {

	private static final long serialVersionUID = -5059881666561301282L;
}
