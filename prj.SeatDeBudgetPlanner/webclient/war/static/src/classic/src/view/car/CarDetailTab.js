/**
 * Car detail tab
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.CarDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCarDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.i18n',
		'SDBP.modelGen.car.CarDetailOTOModel',
		'SDBP.view.car.CarDetailTabController',
		'SDBP.view.car.CarDetailTabViewModel',
		'SDBP.view.car.basic.CarBasicSlaveTab',
		'SDBP.view.car.order.CarOrderSlaveTab',
		'VWG.component.HeaderContainer'
	],

	uses: [
		'SDBP.view.car.planning.PlanningSlaveTab'
	],

	controller: 'sdbpCarDetailTabController',
	viewModel: { type: 'sdbpCarDetailTabViewModel' },

	bind: {
		title: '{title}'
	},

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'vwgHeaderContainer',
			bindToRecord: 'detailData',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			defaults: {
				xtype: 'container',
				flex: 1,
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 140
				}
			},
			items: [
				{
					items: [
						{
							fieldLabel: SDBP.i18n.text.car.detail.field.VIN,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.vin
						}, {
							fieldLabel: SDBP.i18n.text.car.detail.field.COMMISSION_NUMBER_AND_YEAR,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.commissionNumberAndYear
						}, {

							fieldLabel: SDBP.i18n.text.car.detail.field.CUSTOMER_CATEGORY,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.customerCategoryCode
						}, {

							fieldLabel: SDBP.i18n.text.car.detail.field.CAR_MODEL_NAME,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.carBrand
						}
					]
				},
				{
					items: [
						{
							fieldLabel: SDBP.i18n.text.car.detail.field.CARLINECODE,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.carLineCode
						},
						{
							fieldLabel: SDBP.i18n.text.car.detail.field.CAR_MODEL_CODE,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.carModelCode
						},
						{
							fieldLabel: SDBP.i18n.text.car.detail.field.CARLINENAME,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.carLineName
						},
						{
							fieldLabel: SDBP.i18n.text.car.detail.field.CARMODELNAME,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.carModelName
						}
					]
				},
				{
					items: [
						{
							fieldLabel: SDBP.i18n.text.car.detail.field.SELLING_DEALER_NUMBER,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.sellingDealerNumber,
							labelWidth: 130
						},

						{
							fieldLabel: SDBP.i18n.text.car.detail.field.DELIVERY_DEALER_NUMBER,
							metadata: SDBP.modelGen.car.CarDetailOTOModel.metadata.deliveryDealerNumber,
							labelWidth: 130
						}
					]
				}
			]
		},
		{
			xtype: 'bcSlaveTabPanel',
			bind: {
				tabPermissions: '{detailData}',
			},
			flex: 1,
			tabItems: [
				{
					xtype: 'sdbpCarBasicSlaveTab',
					tabPermissionName: SDBP.modelGen.car.CarDetailOTOModel.metadata.viewCarBasicDataPermissionLevel.name
				},
				{
					xtype: 'sdbpCarOrderSlaveTab',
					tabPermissionName: SDBP.modelGen.car.CarDetailOTOModel.metadata.viewCarOrderDataPermissionLevel.name
				},
				{
					xtype: 'sdbpPlanningSlaveTab',
					tabPermissionName: SDBP.modelGen.car.CarDetailOTOModel.metadata.viewCarPlanningDataPermissionLevel.name
				}
			]

		}
	]
});