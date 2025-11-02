package com.bcpraha.prj.sdsc.bl.facade.to.admin.competition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnCustomWidgetLinkType;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnCustomWidgetPosition;

/**
 * <p>
 * Title: {@link BCiCustomWidgetConfigurationITO}
 * </p>
 * <p>
 * Description: The custom widget configuration ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 12. 8. 2017 15:05:42
 */
@PlTO
public interface BCiCustomWidgetConfigurationITO extends BCiInputDataObject {

	/**
	 * Indicates whether the custom widget is active. The other attributes are <code>null</code> if
	 * the widget is not active.
	 *
	 * @return <code>true</code> if the custom widget is active
	 */
	boolean isActive();

	/**
	 * @return the widget position on the sales competition home screen
	 */
	BCnCustomWidgetPosition getPosition();

	/**
	 * @return the title
	 */
	String getTitle();

	/**
	 * Indicates whether the image is changed
	 *
	 * @return <code>true</code> if the image is changed and the image data must be considered
	 */
	boolean isImageChanged();

	/**
	 * @return the text (html)
	 */
	String getText();

	/**
	 * Indicates whether the link is enabled
	 *
	 * @return <code>true</code> if the link is enabled
	 */
	boolean isLinkEnabled();

	/**
	 * @return type of the link or <code>null</code> if the link is not active (
	 * 		{@link #isLinkEnabled()})
	 */
	BCnCustomWidgetLinkType getLinkType();

	/**
	 * @return the URL or <code>null</code> if the link is not active ({@link #isLinkEnabled()})
	 */
	String getLinkUrl();

	/**
	 * @return competition id
	 */
	BCcDataId getCompetitionId();

	/**
	 * Gets change timestamp
	 *
	 * @return change timestamp
	 */
	Long getChangeTimestamp();

}
