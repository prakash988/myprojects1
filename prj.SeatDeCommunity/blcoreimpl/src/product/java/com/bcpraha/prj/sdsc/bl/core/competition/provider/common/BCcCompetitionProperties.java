package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

/**
 * <p>
 * Title: {@link BCcCompetitionProperties}
 * </p>
 * <p>
 * Description: The competition properties
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 2. 7. 2015 13:55:13
 * @version $Rev$
 */
public class BCcCompetitionProperties implements BCiCompetitionProperties {

	public static final BCiCompetitionProperties DEFAULT = new BCcCompetitionProperties(null, null, null);

	private final String awardDescription;
	private final String awardImageCode;
	private final String awardOverlayImageCode;

	/**
	 * Constructs {@link BCcCompetitionProperties}
	 * 
	 * @param aAwardDescription the award description
	 * @param aAwardImageCode the award image code
	 * @param aAwardOverlayImageCode the award overlay image code
	 */
	public BCcCompetitionProperties(String aAwardDescription, String aAwardImageCode, String aAwardOverlayImageCode) {
		super();
		awardDescription = aAwardDescription;
		awardImageCode = aAwardImageCode;
		awardOverlayImageCode = aAwardOverlayImageCode;
	}

	@Override
	public String getAwardDescription() {
		return awardDescription;
	}

	@Override
	public String getAwardImageCode() {
		return awardImageCode;
	}

	@Override
	public String getAwardOverlayImageCode() {
		return awardOverlayImageCode;
	}

}
