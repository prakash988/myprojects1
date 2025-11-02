/**
 *
 * @author adam.dressler
 * @since 19.12.2018
 */
Ext.define('SDSC.community.view.competition.CompetitionRankingListView', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscCompetitionRankingListView',

	viewType: SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_RANKING_LIST,

	viewConfigurationUrl: 'competition/readCompetitionRankingListView.json',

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