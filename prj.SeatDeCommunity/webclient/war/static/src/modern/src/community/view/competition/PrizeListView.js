/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 14. 5. 2019
 */
Ext.define('SDSC.community.view.competition.PrizeListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscPrizeListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.PRIZE_LIST,
	viewConfigurationUrl: 'prize/readPrizeListView.json',
	refreshConfigurationOnShow: true

});