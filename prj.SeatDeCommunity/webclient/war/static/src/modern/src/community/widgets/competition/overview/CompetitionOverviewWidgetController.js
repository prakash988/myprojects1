/**
 *
 * @author adam.dressler
 * @since 15.02.2019
 */
Ext.define('SDSC.community.widgets.competition.overview.CompetitionOverviewWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscCompetitionOverviewWidgetController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.RequestUtils'
	],

	onRefresh: function () {
		var view = this.getView(),
			vm = this.getViewModel(),
			getWidgetContextData = view.getWidgetContextData(),
			competitionOverviewId = getWidgetContextData.competitionOverviewId,
			headerCnt = view.lookupReference('headerCnt');

		vm.set('competitionId', view.getWidgetContextData().competitionId);

		BC.utils.RequestUtils
			.ajax({
				url: 'competition/readCompetitionOverview.json',
				tContext: vm.get('tContext'),
				params: {
					competitionOverviewId: competitionOverviewId
				}
			})
			.then(function (result) {
				/** @type {SDSC.competition.common.CompetitionOverviewOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('competitionOverview', data);
					vm.set('hideSalesmanStatus', data.salesmanStatusViewingPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
					vm.set('linkButtonHidden', data.competitionViewingPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name);
					var linkCls = data.competitionViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name ? ' link-cursor' : '';
					var layoutCls = data.competitionCode + '-layout-' + view.layoutIdent;
					vm.set('headerCls', data.competitionCode + '-competition-overview-header ' + linkCls + ' ' + layoutCls);
					headerCnt.fireEvent('changeHeaderCls', { cls: data.competitionCode + '-competition-overview-header ' + linkCls + ' ' + layoutCls })
				}
			})
			.done();
	}
});