/**
 * ProtocolBenefitDialog
 *
 * @author petr.darbujan
 * @since 05.01.2023
 */
Ext.define('PSAFS.component.protocol.benefitGrid.ProtocolBenefitDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolBenefitDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.component.form.TextArea',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel'
	],
	title: PSAFS.i18n.text.protocolDetail.benefitList.dialog.title.ADDITIONAL_BENEFITS_DIALOG,

	config: {
		benefitRecord: null,
		benefitListGrid: null
	},

	modal: true,
	modeHolder: true,

	mode: 'edit',
	width: 600,
	form: {
		markEditableFields: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onBenefitDialogSave',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onButtonClose',
				modeBehavior: null
			})
		],
		items: [
			{
				xtype: 'bcComboBox',
				name: 'benefit',
				fieldLabel: PSAFS.i18n.text.protocolDetail.benefitList.grid.column.label.BENEFIT,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				allowBlank: false,
				valueField: PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel.metadata.benefitId.name,
				displayField: PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel.metadata.benefitName.name,
				bind: {
					store: '{benefitComboStore}'
				},
				listeners: {
					select: 'onBenefitComboBoxSelect'
				},
				width: 200
			}, {
				xtype: 'bcTextArea',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
				fieldLabel: PSAFS.i18n.text.protocolDetail.benefitList.grid.column.label.DESCRIPTION,
				metadata: PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel.metadata.description,
				labelStyle: 'vertical-align: top; padding-top: 5px',
			}
		]
	},

	updateBenefitRecord: function (benefitRecord) {
		if (benefitRecord) {
			this.down('bcComboBox').setSelection(benefitRecord);
			this.down('bcTextArea').setValue(benefitRecord.get('description'));
		}
	},

	onShow: function(){
		this.down('bcComboBox').setAllowBlank(false);
		this.down('bcTextArea').setAllowBlank(false);
		this.callParent([arguments]);
	}

});