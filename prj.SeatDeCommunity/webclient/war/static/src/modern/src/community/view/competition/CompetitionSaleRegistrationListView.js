/**
 * CompetitionSaleRegistrationListView
 *
 * @author Sreeraj Rajappan
 * @since 23-01-2019
 */
Ext.define('SDSC.community.view.competition.CompetitionSaleRegistrationListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscCompetitionSaleRegistrationListView',


	viewType: SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALE_REGISTRATION_LIST,

	viewConfigurationUrl: 'competition/readCompetitionSaleRegistrationListView.json',

	readViewConfiguration: function (callback) {
		var me = this,
			params = { viewType: me.getViewType().name };

		if (this.getViewParams()) {
			Ext.apply(params, this.getViewParams());
		}
		BC.utils.RequestUtils
			.ajax({
				url: me.getViewConfigurationUrl(),
				params: params
			})
			.then(function (result) {
				if (result.success && result.data) {
					me.layoutConfiguration = result.data;
					(callback)
						? callback()
						: me.doReconfigureColumns();
				}
			})
			.done();
	}
});