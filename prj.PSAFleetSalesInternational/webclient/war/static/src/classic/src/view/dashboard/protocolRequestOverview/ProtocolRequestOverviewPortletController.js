/**
 * Protocol Request Overview Portlet Controller
 *
 * @author priyanka.khatawate
 * @since 25-02-2021
 */
Ext.define('PSAFS.view.dashboard.protocolRequestOverview.ProtocolRequestOverviewPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolRequestOverviewPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils'
	],

	uses: [
		'PSAFS.modelGen.system.OwnerAssignmentFilterITOModel'
	],

	onRender: function () {
		this.onRefresh();
	},

	onRefresh: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			statusPanel = this.lookupReference('statusPanel'),
			filter = this.createOwnerAssignmentFilterITO(),
			params = {
				filter: filter,
				useDefault: vm.get('defaultView')
			};

		v.setLoading(true);


		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestOverview.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {PSAFS.protocol.request.ProtocolRequestOverviewOTO} data */
					const data = result.data;
					if (result.success && data) {
						vm.set('protocolRequestOverviewData', data);
						vm.set('ownerAssignmentFilter', data.ownerAssignmentFilter);
						vm.set('viewProtocolRequestListPermissionLevel', data.viewProtocolRequestListPermissionLevel);

						let protocolRequestStatusOverviewList = data.protocolRequestStatusOverviewList,
							len = protocolRequestStatusOverviewList.length,
							items = [],
							item;

						statusPanel.removeAll();
						vm.set('defaultView', false);

						vm.notify();
						for (let i = 0; i < len; i++) {
							item = {
								fieldLabel: '- ' + protocolRequestStatusOverviewList[i].state.text,
								value: protocolRequestStatusOverviewList[i],
							};
							items.push(item);
						}

						statusPanel.add(items);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @returns {PSAFS.system.OwnerAssignmentFilterITO}
	 */
	createOwnerAssignmentFilterITO: function () {
		/** @type {PSAFS.system.OwnerAssignmentFilterITO} */
		let r;
		/** @type {PSAFS.protocol.request.ProtocolRequestOverviewOTO}  */
		const data = this.getViewModel().get('protocolRequestOverviewData');

		if (data && data.ownerAssignmentFilter) {
			r = BC.utils.RecordUtils.getByTOMetadata(data.ownerAssignmentFilter, PSAFS.modelGen.system.OwnerAssignmentFilterITOModel.metadata, true);
			if (BC.utils.BehaviorUtils.isEnabled(data.ownerAssignmentFilter.ownerUserFiledPermissionLevel)) {
				r.ownerAreaId = null;
			}
			if (BC.utils.BehaviorUtils.isEnabled(data.ownerAssignmentFilter.ownerAreaFieldPermissionLevel)) {
				r.ownerUserId = null;
			}
		} else {
			r = BC.utils.RecordUtils.createNullTOByMetadata(PSAFS.modelGen.system.OwnerAssignmentFilterITOModel.metadata);
		}
		return r;
	},

	linkRenderer: function (value) {
		if (Ext.isDefined(value)) {
			const me = this,
				vm = me.getViewModel(),
				/** @type {PSAFS.system.OwnerAssignmentFilterOTO} ownerAssignmentFilter */
				ownerAssignmentFilter = vm.get('protocolRequestOverviewData.ownerAssignmentFilter'),
				label = Ext.isObject(value) ? value.count : value,
				browseGridConfig = {
					gridConfigCode: value.gridViewType || PSAFS.EnumMetadata.grid.ProtocolRequestGridViewType.constants.PROTOCOL_REQUEST_OVERVIEW.name,
					ownerUserId: BC.utils.RecordUtils.idOf(ownerAssignmentFilter.ownerUser),
					ownerAreaId: BC.utils.RecordUtils.idOf(ownerAssignmentFilter.ownerArea),
					ownerAssignmentFilterType: BC.utils.RecordUtils.idOf(ownerAssignmentFilter.filterType),
					state: BC.utils.RecordUtils.idOf(value.state)
				};

			if (BC.utils.BehaviorUtils.isEnabled(vm.get('viewProtocolRequestListPermissionLevel'))) {
				return BC.utils.LinkUtils.generateLink(label, function () {
						PSAFS.MainTabPanel.openProtocolRequestBrowseTab(browseGridConfig);
					}, label
				);

			} else {
				return label;
			}
		} else {
			return 0;
		}
	},

	onPortletButtonClick: function () {
		PSAFS.MainTabPanel.openProtocolRequestBrowseTab();
	},

	onFilterTypeSelect: function (cmp, value) {
		if (cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus)) {
			const me = this,
				vm = me.getViewModel();
			vm.set('protocolRequestOverviewData.ownerAssignmentFilter', value);
			me.onRefresh();
		}
	},

	onOwnerSelect: function (cmp, value) {
		if (cmp.hasFocus || (cmp.picker && cmp.picker.hasFocus)) {
			this.onRefresh();
		}
	}
});