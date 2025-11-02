/**
 * Car Bulk Modify Dialog
 *
 * @author jan.milota
 * @since 20.10.2015
 */
Ext.define('SDBP.view.car.CarBulkModifyDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpCarBulkModifyDialog',

	requires: [
		'BC.component.Button',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.Anchor',
		'Ext.layout.container.Table',
		'Ext.toolbar.Fill',
		'SDBP.component.car.ValueDescriptionEditor',
		'SDBP.i18n',
		'SDBP.modelGen.car.ChangedCarDataITOModel'
	],

	reference: 'bulkModifyDialog',

	closable: false,
	hidden: true,
	modal: true,
	// constrain: true,
	validateOnShow: true,
	resetOnShow: true,

	modeHolder: true,

	bind: {
		title: '{bulkModifyDialogTitle}'
	},

	form: {
		xtype: 'bcFormPanel',
		reference: 'bulkModifyFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			'->',
			BC.component.Button.createButtonSave({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				formBind: true,
				handler: 'onBulkModify'
			}),
			BC.component.Button.createButtonClose({
				handler: 'onBulkModifyCloseDialog'
			})
		],

		layout: {
			type: 'table',
			columns: 4
		},

		defaults: {
			xtype: 'fieldset',
			cls: 'sdbpCarBulkModifyDialog-fieldset',
			checkboxToggle: true,
			checkbox: {
				isFormField: false
			},
			listeners: {
				beforeexpand: 'onFieldsetBeforeExpand',
				beforecollapse: 'onFieldsetBeforeCollapse'
			},
			defaults: {
				xtype: 'sdbpValueDescriptionEditor',
				nullValueAsNull: true,
				name: 'firstRegistrationDate',
				requireChangeComment: true,
				disabled: true,
				labelWidth: 80,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				valueEditorConfig: {
					width: 200
				},
				deltaEditorConfig: {
					width: 200
				},
				descriptionEditorConfig: {
					allowBlank: false,
					width: 300
				}
			}
		},
		items: [
			{
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.PLANNEDTRANSSHIPPOINTARRIVALDATE,
				bind: {
					modeBehavior: '{plannedTransshipPointArrivalDateModeBehavior}'
				},
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.plannedTransshipPointArrivalDateValue }]
			}, {
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.PLANNEDTRANSSHIPPOINTDEPARTUREDATE,
				bind: {
					modeBehavior: '{plannedTransshipPointDepartureDateModeBehavior}'
				},
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.plannedTransshipPointDepartureDateValue }]
			}, {
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.CORRECTEDACTUALTRANSSHIPPOINTARRIVALDATEVALUE,
				bind: {
					modeBehavior: '{correctedActualTransshipPointArrivalDateValueModeBehavior}'
				},
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.correctedActualTransshipPointArrivalDateValue }]
			}, {
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.CORRECTEDACTUALTRANSSHIPPOINTDEPARTUREDATE,
				bind: { modeBehavior: '{correctedActualTransshipPointDepartureDateModeBehavior}' },
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.correctedActualTransshipPointDepartureDateValue }]
			},
			{
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.PLANNEDCUSTOMERDELIVERYDATE,
				bind: {
					modeBehavior: '{plannedCustomerDeliveryDateModeBehavior}'
				},
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.plannedCustomerDeliveryDateValue }]
			},
			{
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.PLANNEDSTOCKARRIVALDATE,
				bind: {
					modeBehavior: '{plannedStockArrivalDateModeBehavior}'
				},
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.plannedStockArrivalDateValue }]
			},
			{
				title: SDBP.i18n.text.view.car.CarBulkModifyDialog.block_title.CORRECTEDACTUALSTOCKARRIVALDATE,
				bind: {
					modeBehavior: '{correctedActualStockArrivalDateModeBehavior}'
				},
				items: [{ metadata: SDBP.modelGen.car.ChangedCarDataITOModel.metadata.correctedActualStockArrivalDateValue }]
			},


		]
	}
});
