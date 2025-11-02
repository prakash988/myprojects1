/**
 * ProtocolOverviewPortlet Controller
 *
 * @author bretislav.kindl
 * @since 25.02.2021
 */
Ext.define('PSAFS.view.dashboard.ProtocolOverviewPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolOverviewPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.ProtocolOverviewOTOModel'
	],

	onRefresh: function () {
		const me = this,
			params = {
				customerCareUserRole: null,
				ownerUserId: null,
				useDefault: true
			};

		me.pullProtocolOverviewData(params);
	},

	pullProtocolOverviewData: function (params) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			ownerTypeCombo = me.lookupReference('ownerTypeCombo'),
			protocolOverviewUserCombo = me.lookupReference('protocolOverviewUserCombo');
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolOverview.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.ProtocolOverviewOTO} data */
				const data = result.data;
				if (result.success && data) {
					vm.set('customerCareUserRole', data.customerCareUserRole);
					ownerTypeCombo.setValue(data.customerCareUserRole);
					vm.set('ownerUserId', BC.utils.RecordUtils.idOf(data.ownerUser));
					protocolOverviewUserCombo.setValue(data.ownerUser);
					vm.set(
						PSAFS.modelGen.protocol.ProtocolOverviewOTOModel.metadata.customerCareUserRoleFilterModificationPermissionLevel.name,
						data.customerCareUserRoleFilterModificationPermissionLevel
					);
					vm.set(
						PSAFS.modelGen.protocol.ProtocolOverviewOTOModel.metadata.viewProtocolListPermissionLevel.name,
						data.viewProtocolListPermissionLevel
					);
					vm.notify();
					me.fillProtocolOverviewContainers(data.responsibleUserGroupList, data.stateList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * Fills ProtocolOverviewPortlet containers
	 * @param {PSAFS.protocol.ProtocolOverviewItemOTO[]} responsibleUserGroupList
	 * @param {PSAFS.protocol.ProtocolOverviewItemOTO[]} stateList
	 */
	fillProtocolOverviewContainers: function (responsibleUserGroupList, stateList) {
		const me = this,
			protocolStatusContainer = me.lookupReference('protocolStatusContainer'),
			responsibleNextStepContainer = me.lookupReference('responsibleNextStepContainer');
		let protocolStatusItemList = [],
			responsibleNextStepItemList = [];
		protocolStatusContainer.removeAll();
		responsibleNextStepContainer.removeAll();

		responsibleUserGroupList.forEach(function (item) {
			responsibleNextStepItemList.push({
				fieldLabel: ' - ' + item.responsibleUserGroup.text,
				value: item,
				renderer: 'displayRenderer'
			});
		});

		stateList.forEach(function (item) {
			protocolStatusItemList.push({
				fieldLabel: ' - ' + item.state.text,
				value: item,
				renderer: 'displayRenderer'
			});
		});
		responsibleNextStepContainer.add(responsibleNextStepItemList);
		protocolStatusContainer.add(protocolStatusItemList);
	},

	/**
	 * @param {PSAFS.protocol.ProtocolOverviewItemOTO} value
	 * @return {number|*}
	 */
	displayRenderer: function (value) {
		const me = this,
			vm = me.getViewModel();
		if (Ext.isDefined(value)) {
			const label = value.protocolCount;
			if (vm.get('viewProtocolListPermissionLevel') === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				const ownerUserId = vm.get('ownerUserId');
				let browseGridConfig = {
					gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.PROTOCOL_OVERVIEW.name,
					customerCareUserRole: vm.get('customerCareUserRole'),
					protocolState: value.state,
					responsibleUserGroup: value.responsibleUserGroup,
					ownerUserId: ownerUserId
				};

				return BC.utils.LinkUtils.generateLink(label, function () {
					PSAFS.MainTabPanel.openProtocolBrowseTab(null, browseGridConfig);
					}, label
				);
			} else {
				return label;
			}
		} else {
			return 0;
		}
	},

	onOwnerTypeSelect: function (c, newVal) {
		const me = this,
			vm = me.getViewModel(),
			oldVal = vm.get('customerCareUserRole');
		if (newVal.id !== oldVal.id) {
			let params = {
				customerCareUserRole: newVal.id,
				ownerUserId: null,
				useDefault: false
			};
			me.pullProtocolOverviewData(params);
		}
	},

	onOwnerSelect: function (c, newVal) {
		const me = this,
			vm = me.getViewModel(),
			newId = BC.utils.RecordUtils.idOf(newVal),
			oldId = vm.get('ownerUserId');
		if (newId !== oldId) {
			let params = {
				customerCareUserRole: BC.utils.RecordUtils.idOf(vm.get('customerCareUserRole')),
				ownerUserId: newId,
				useDefault: false
			};
			me.pullProtocolOverviewData(params);
		}
	},

	onButtonClick: function () {
		PSAFS.MainTabPanel.openProtocolBrowseTab();
	}
});