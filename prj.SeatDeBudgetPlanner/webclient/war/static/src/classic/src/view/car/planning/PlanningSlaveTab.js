/**
 * Planung Slave Tab
 *
 * @author bretislav.kindl
 * @since 27.09.2021
 */
Ext.define('SDBP.view.car.planning.PlanningSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpPlanningSlaveTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.component.car.CalculatedFieldBox',
		'SDBP.component.car.VersionableEditBox',
		'SDBP.i18n',
		'SDBP.modelGen.car.CarPlanningDataOTOModel',
		'SDBP.modelGen.car.ChangedCarPlanningDataITOModel',
		'SDBP.view.car.planning.PlanningSlaveTabController',
		'SDBP.view.car.planning.PlanningSlaveTabViewModel'
	],


	viewModel: {
		type: 'sdbpPlanningSlaveTabModel'
	},

	controller: 'sdbpPlanningSlaveTabController',

	title: SDBP.i18n.text.car.planning.PlanningSlaveTab.title.ORDER,

	listeners: {
		render: 'onRefresh'
	},

	layout: 'vbox',
	scrollable: true,

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'planningData',
			requiredFieldMarker: false,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			defaults: {
				xtype: 'fieldset',
				margin: '0 16 0 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				width: 428,
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 250,
					displayFieldConfig: {
						width: 90
					}
				}
			},
			items: [
				{
					items: [
						{
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.productionDate,
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.PRODUCTIONDATE,
						},
						{
							xtype: 'box'
						},
						{
							xtype: 'sdbpCalculatedFieldBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDTRANSSHIPPOINTARRIVALDATE,
							dialogTitle: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDTRANSSHIPPOINTARRIVALDATE_DIALOGTITLE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedTransshipPointArrivalDate,
							renderer: 'dateRenderer',
							listeners: {
								render: 'onVersionableEditBoxRender'
							},
							displayFieldConfig: {
								width: 110
							},
							bind: {
								descriptorData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedTransshipPointArrivalDateDescriptor.name + '}'
							}
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.PLANNEDTRANSSHIPPOINTARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedTransshipPointArrivalDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.plannedTransshipPointArrivalDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onPlannedTransshipPointArrivalDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedTransshipPointArrivalDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedTransshipPointArrivalDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.ACTUALTRANSSHIPPOINTARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.actualTransshipPointArrivalDate
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CORRECTEDACTUALTRANSSHIPPOINTARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualTransshipPointArrivalDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.correctedActualPlannedTransshipPointArrivalDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onCorrectedActualPlannedTransshipPointArrivalDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualTransshipPointArrivalDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualTransshipPointArrivalDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CURRENTTRANSSHIPPOINTARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.currentTransshipPointArrivalDate
						},
						{
							xtype: 'box'
						},
						{
							xtype: 'sdbpCalculatedFieldBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDTRANSSHIPPOINTDEPARTUREDATE,
							dialogTitle: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDTRANSSHIPPOINTDEPARTUREDATE_DIALOGTITLE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedTransshipPointDepartureDate,
							renderer: 'dateRenderer',
							listeners: {
								render: 'onVersionableEditBoxRender'
							},
							displayFieldConfig: {
								width: 110
							},
							bind: {
								descriptorData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedTransshipPointDepartureDateDescriptor.name + '}'
							}
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.PLANNEDTRANSSHIPPOINTDEPARTUREDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedTransshipPointDepartureDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.plannedTransshipPointDepartureDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onPlannedTransshipPointDepartureDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedTransshipPointDepartureDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedTransshipPointDepartureDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.ACTUALTRANSSHIPPOINTDEPARTUREDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.actualTransshipPointDepartureDate
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CORRECTEDACTUALTRANSSHIPPOINTDEPARTUREDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualTransshipPointDepartureDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.correctedActualPlannedTransshipPointDepartureDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onCorrectedActualTransshipPointDepartureDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualTransshipPointDepartureDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualTransshipPointDepartureDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CURRENTTRANSSHIPPOINTDEPARTUREDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.currentTransshipPointDepartureDate
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.INVOICEDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.invoiceDate
						}
					]
				},
				{
					items: [
						{
							xtype: 'box'
						},
						{
							xtype: 'box'
						},
						{
							xtype: 'sdbpCalculatedFieldBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDSTOCKARRIVALDATE,
							dialogTitle: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDSTOCKARRIVALDATE_DIALOGTITLE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedStockArrivalDate,
							renderer: 'dateRenderer',
							listeners: {
								render: 'onVersionableEditBoxRender'
							},
							displayFieldConfig: {
								width: 110
							},
							bind: {
								// historyList: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedStockArrivalDateHistoryList.name + '}',
								descriptorData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedStockArrivalDateDescriptor.name + '}'
							}
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.PLANNEDSTOCKARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedStockArrivalDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.plannedStockArrivalDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onPlannedStockArrivalDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedStockArrivalDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedStockArrivalDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.ACTUALSTOCKARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.actualStockArrivalDate
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CORRECTEDACTUALSTOCKARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualStockArrivalDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.correctedActualStockArrivalDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onCorrectedActualStockArrivalDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualStockArrivalDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.correctedActualStockArrivalDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CURRENTSTOCKARRIVALDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.currentStockArrivalDate
						},
						{
							xtype: 'box'
						},
						{
							xtype: 'sdbpCalculatedFieldBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDCUSTOMERDELIVERYDATE,
							dialogTitle: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CALCULATEDCUSTOMERDELIVERYDATE_DIALOGTITLE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedCustomerDeliveryDate,
							renderer: 'dateRenderer',
							listeners: {
								render: 'onVersionableEditBoxRender'
							},
							displayFieldConfig: {
								width: 110
							},
							bind: {
								descriptorData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.calculatedCustomerDeliveryDateDescriptor.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.EXPECTEDCUSTOMERDELIVERYDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.expectedCustomerDeliveryDate
						},
						{
							xtype: 'sdrpVersionableEditBox',
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.PLANNEDCUSTOMERDELIVERYDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedCustomerDeliveryDate,
							submitMetadata: SDBP.modelGen.car.ChangedCarPlanningDataITOModel.metadata.plannedCustomerDeliveryDateValue,
							renderer: 'dateRenderer',
							forceRequireChangeComment: true,
							listeners: {
								valuechanged: 'onPlannedCustomerDeliveryDateChanged',
								render: 'onVersionableEditBoxRender'
							},
							bind: {
								editingPermissionLevel: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedCustomerDeliveryDateModificationPermissionLevel.name + '}',
								historyData: '{planningData.' + SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.plannedCustomerDeliveryDateHistoryList.name + '}'
							}
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.REPORTEDCUSTOMERDELIVERYDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.reportedCustomerDeliveryDate
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.ACTUALCUSTOMERDELIVERYDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.actualCustomerDeliveryDate
						},
						{
							fieldLabel: SDBP.i18n.text.car.planing.PlanningSlaveTab.field.CURRENTCUSTOMERDELIVERYDATE,
							metadata: SDBP.modelGen.car.CarPlanningDataOTOModel.metadata.currentCustomerDeliveryDate
						}
					]
				}
			]

		}
	]
});