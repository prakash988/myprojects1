/**
 * Protocol Request Responsibility Portlet Controller
 *
 * @author priyanka.khatawate
 * @since 04-03-2021
 */
Ext.define('PSAFS.view.dashboard.protocolRequestResponsibilityOverview.ProtocolRequestResponsibilityOverviewPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolRequestResponsibilityOverviewPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils'
	],

	onRefresh: function () {
		const v = this.getView(),
			vm = this.getViewModel();
		let params;

		v.setLoading(true);

		params = {
			responsibleUserId: vm.get('responsibleUserId')
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestResponsibilityOverview.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {PSAFS.protocol.request.ProtocolRequestResponsibilityOverviewOTO} data */
					const data = result.data;
					if (result.success && data) {
						vm.set('protocolRequestResponsibilityOverviewData', data);
						vm.set('responsibleUserId', BC.utils.RecordUtils.idOf(data.responsibleUser));
						vm.set('viewProtocolRequestListPermissionLevel', data.viewProtocolRequestListPermissionLevel);

					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	linkRenderer: function (value) {
		if (Ext.isDefined(value)) {
			const me = this,
				vm = me.getViewModel(),
				responsibleUserId = vm.get('responsibleUserId'),
				label = Ext.isObject(value) ? value.count : value,
				browseGridConfig = {
					gridConfigCode: value.gridViewType || PSAFS.EnumMetadata.grid.ProtocolRequestGridViewType.constants.PROTOCOL_REQUEST_OVERVIEW.name,
					responsibleUserId: responsibleUserId
				};
			if (BC.utils.BehaviorUtils.isEnabled(vm.get('viewProtocolRequestListPermissionLevel'))) {
				return BC.utils.LinkUtils.generateLink(label, function () {
						PSAFS.MainTabPanel.openProtocolRequestBrowseTab(browseGridConfig, responsibleUserId);
					}, label
				);
			} else {
				return label;
			}
		} else {
			return 0;
		}
	},

	onPortletClick: function () {
		PSAFS.MainTabPanel.openProtocolRequestBrowseTab();
	},

	onResponsibleUserSelect: function (cmp, value) {
		if (cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus)) {
			const me = this,
				vm = me.getViewModel();
			vm.set('responsibleUserId', BC.utils.RecordUtils.idOf(value));
			me.onRefresh();
		}
	}
});