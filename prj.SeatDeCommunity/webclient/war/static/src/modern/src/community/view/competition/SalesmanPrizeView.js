/**
 * Salesman prize view
 *
 * @author simon.kohout
 * @since 07.05.2019
 */
Ext.define('SDSC.community.view.competition.SalesmanPrizeView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscSalesmanPrizeView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.SALESMAN_PRIZE,

	viewConfigurationUrl: 'prize/readSalesmanPrizeView.json',
});