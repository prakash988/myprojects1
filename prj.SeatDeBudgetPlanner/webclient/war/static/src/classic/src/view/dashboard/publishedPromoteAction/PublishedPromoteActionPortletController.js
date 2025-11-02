/**
 * Published Promote Action Portlet Controller
 *
 * @author ilja.meleskevic
 * @since 17/10/2023
 */
Ext.define('SDBP.view.dashboard.publishedPromoteAction.PublishedPromoteActionPortletController', {
	extend: 'VWG.component.dashboard.PortletController',
	alias: 'controller.sdbpPublishedPromoteActionPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.view.planning.monetary.PromoteActionBrowseTab',

	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel();
		const params = {
			publishedSince: vm.get('publishedPromoteActionPortletData.publishedSince'),
			publishedUntil: vm.get('publishedPromoteActionPortletData.publishedUntil')
		};

		vm.set('loadingPending', true);
		me.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readPublishedPromoteActionOverview.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

					/** @type {SDBP.modelGen.planning.monetary.action.PublishedPromoteActionOverviewOTOModel} data */
					const data = result.data;
					if (result.success && data) {
						vm.set('publishedPromoteActionPortletData', data);
					}
					vm.set('loadingPending', false);
				}
			).always(me.setLoading.bind(me, false))
			.done();
	},

	isValid: function (vm) {
		if (vm.get('loadingPending')) {
			return false;
		}
		const dateFields = this.getView().query('bcDateField');
		return !!(dateFields[0].isValid() && dateFields[1].isValid());

	},

	linkRenderer: function (value) {
		const me = this,
			vm = me.getViewModel();

		const gridConfig = SDBP.EnumMetadata.grid.PromoteActionGridViewType.constants.PUBLISHED.name,
			permissionLevel = vm.get('publishedPromoteActionPortletData.viewPromoteActionListPermissionLevel');

		if (!Ext.isEmpty(permissionLevel)) {
			if (permissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				return BC.utils.LinkUtils.generateLink(value, function () {
					SDBP.MainTabPanel.openTab({
						xtype: 'sdbpPromoteActionBrowseTab',
						viewModel: {
							data: {
								gridConfig: gridConfig,
								publishedSince: vm.get('publishedPromoteActionPortletData.publishedSince'),
								publishedUntil: vm.get('publishedPromoteActionPortletData.publishedUntil')
							}
						}
					});
				});
			} else {
				return value;
			}
		} else {
			return value;
		}
	},

	onImageButtonClick: function () {
		SDBP.MainTabPanel.openTab({
			xtype: 'sdbpPromoteActionBrowseTab',
			viewModel: {
				data: {
					gridConfig: SDBP.EnumMetadata.grid.PromoteActionGridViewType.constants.PUBLISHED.name
				}
			}
		});
	},
	onDateFieldChange: function (datePicker, newValue) {
		const vm = this.getViewModel();
		vm.set('publishedPromoteActionPortletData.' + datePicker.name, newValue);
		vm.notify();
		if (this.isValid(vm)) {
			this.onRefresh();
		}
	}

});