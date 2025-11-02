/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 08.01.2019
 */
Ext.define('SDSC.community.view.competition.CompetitionInformationView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscCompetitionInformationView',

	viewConfigurationUrl: 'competition/readCompetitionInformationView.json',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_INFORMATION
});