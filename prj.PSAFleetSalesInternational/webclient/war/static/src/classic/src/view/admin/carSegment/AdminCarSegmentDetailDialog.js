/**
 * Car Segment Detail Dialog
 *
 * @author Marek Svoboda
 * @since 25-03-2021
 */
Ext.define('PSAFS.view.admin.carSegment.AdminCarSegmentDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsAdminCarSegmentDetailDialog',

	requires: [
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel'
	],

	useDefaultPadding: true,

	width: 500,
	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	autoForceMode: true,

	bind: {
		mode: '{detailDialogMode}',
		title: PSAFS.i18n.text.admin.carSegment.detail.title.DETAIL_TITLE + '{modeTitle}'
	},

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'carSegmentDetailData',
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			PSAFS.component.Button.createButtonDelete({
				handler: 'onCarSegmentDelete',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				bind: {
					modeBehavior: '{carSegmentDetailDeletePermission}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonEdit({
				handler: 'onCarSegmentEditClick',
				bind: {
					modeBehavior: '{carSegmentDetailModificationPermission}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				handler: 'onCarSegmentSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				disabled: true,
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCarSegmentCancel',
				hidden: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCarSegmentDetailDialogClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForEditOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		defaults: {
			margin: '5 0 0 0',
			labelWidth: 105
		},
		items: [
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.carSegment.detail.form.field.CAR_SEGMENT_CODE_LABEL,
				metadata: PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.carSegmentCode,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.admin.carSegment.detail.form.field.CAR_SEGMENT_NAME_LABEL,
				metadata: PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.carSegmentName,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcLocalizedEnumCombo',
				enumName: PSAFS.EnumMetadata.car.CarUtilizationType.systemName,
				fieldLabel: PSAFS.i18n.text.admin.carSegment.detail.form.field.CARUTILIZATIONTYPE,
				metadata: PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.carUtilizationType,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.LOCAL_LABEL,
				metadata: PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.marketCarSegmentDescription,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.LOCAL_MODELS,
				metadata: PSAFS.modelGen.admin.carsegment.CarSegmentDetailOTOModel.metadata.marketCarModels,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				labelStyle: 'vertical-align: top; padding-top: 10px;',
				height: 100
			}
		]
	}
})