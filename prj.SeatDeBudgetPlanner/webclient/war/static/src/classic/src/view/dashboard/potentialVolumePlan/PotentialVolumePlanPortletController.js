/**
 * Potential Volume Plan Portlet Controller
 *
 * @author petr.darbujan
 * @since 26.10.2021
 */
Ext.define('SDBP.view.dashboard.potentialVolumePlan.PotentialVolumePlanPortletController', {
	extend: 'VWG.component.dashboard.PortletController',
	alias: 'controller.sdbpPotentialVolumePlanPortletController',

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel',
		'SDBP.view.car.CarBrowseTab',
		'SDBP.view.planning.PlanningTab'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		me.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/readPotentialVolumePlanOverview.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {SDBP.planning.volume.potential.PotentialVolumePlanOverviewOTO} data */
					var data = result.data;
					if (result.success && data) {
						vm.set('portletData', data);

						const portletButton = me.lookupReference('portletButton')
						if (BC.utils.BehaviorUtils.isEnabled(data.viewVolumePlanningDataPermissionLevel)) {
							portletButton.setDisabled(false);
						} else {
							portletButton.setDisabled(true);
						}
					}
				}
			).always(me.setLoading.bind(me, false))
			.done();
	},

	/**
	 *
	 * @param {number} value
	 * @param {BC.component.form.DisplayField} field
	 * @returns {Number | String}
	 */
	linkRenderer: function (value, field) {
		const m = SDBP.modelGen.planning.volume.potential.PotentialVolumePlanOverviewOTOModel.metadata,
			c = SDBP.EnumMetadata.grid.CarGridViewType.constants;
		let gridConfigCode = c.DEFAULT.name;

		if (field.name === m.transshipPointDelayedArrivalCarCount.name) {
			gridConfigCode = c.DELAYED_TRANSSHIP_POINT_ARRIVAL.name;
		} else if (field.name === m.transshipPointDelayedDepartureCarCount.name) {
			gridConfigCode = c.DELAYED_TRANSSHIP_POINT_DEPARTURE.name;
		} else if (field.name === m.stockDelayedArrivalCarCount.name) {
			gridConfigCode = c.DELAYED_STOCK_ARRIVAL.name;
		} else if (field.name === m.customerDelayedDeliveryCarCount.name) {
			gridConfigCode = c.DELAYED_CUSTOMER_DELIVERY.name;
		}

		const portletData = this.getViewModel().get('portletData');

		if (portletData && BC.utils.BehaviorUtils.isEnabled(portletData[m.viewCarListPermissionLevel.name])) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				//SDBP.MainTabPanel.openCarBrowseTab();
				SDBP.MainTabPanel.openTab({
					xtype: 'sdbpCarBrowseTab',
					viewModel: {
						data: {
							gridConfigCode: gridConfigCode
						}
					}
				});
			});
		} else {
			return value;
		}
	},

	onImageButtonClick: function () {

		/** @type {SDBP.planning.volume.potential.PotentialVolumePlanOverviewOTO} */
		const portletData = this.getViewModel().get('portletData');

		if (portletData && BC.utils.BehaviorUtils.isEnabled(portletData.viewVolumePlanningDataPermissionLevel)) {
			SDBP.MainTabPanel.openTab({
				xtype: 'sdbpPlanningTab',

			});
		}
	},

	linkPlanningTabRenderer: function (value) {
		return BC.utils.LinkUtils.generateLink(value, function () {
			SDBP.MainTabPanel.openTab({
				xtype: 'sdbpPlanningTab',

			});
		});
	},
});