/**
 * Calculated Field Box
 *
 * @author bretislav.kindl
 * @since 05.10.2021
 */
Ext.define('SDBP.component.car.CalculatedFieldBox', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.sdbpCalculatedFieldBox',

	mixins: {
		fieldMixin: 'Ext.form.field.Field',
		metadataMixin: 'BC.component.form.mixin.FieldMetadataMixin'
	},

	requires: [
		'BC.EnumMetadata',
		'BC.component.DialogWindow',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'SDBP.EnumMetadata',
		'SDBP.i18n'
	],

	uses: [
		'BC.component.Button',
		'SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog',
		'SDBP.view.admin.parameter.stock.detail.StockPlanningDetailDialog',
		'SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog'
	],

	config: {
		lockable: false,
		allowBlank: true,
		buttonWidth: 25,
		displayFieldConfig: {},
		tooltip: undefined,
		inconsistentStyle: undefined,
		descriptorData: undefined,
		renderParentSelector: 'bcSlaveTab',
		dialogTitle: 'dummy-dialog-title'
	},

	cls: 'calculatedFieldBox',

	renderer: undefined,

	/**
	 * @private
	 * @readonly
	 * @property
	 */
	displayField: undefined,
	/**
	 * @private
	 * @readonly
	 * @property
	 */
	calculationDialog: undefined,

	layout: {
		type: 'hbox',
		align: 'middle'
	},

	initComponent: function () {

		var me = this,
			field = me.getDisplayField(),
			buttons = me.getButtons();

		me.items = [field].concat(buttons);

		me.callParent(arguments);
	},

	getDisplayField: function () {

		var me = this,
			displayFieldConfig = me.getDisplayFieldConfig();

		if (me.displayField) {
			return me.displayField;
		}

		var displayField = {};

		if (me.renderer) {
			displayField.renderer = me.renderer;
			delete me.renderer;
		}

		if (!displayFieldConfig || !displayFieldConfig.xtype) {
			switch (me.dataType) {
				case 'BCiKeyValueOTO':
				case 'Date' :
					displayField.xtype = 'bcDisplayField';
					break;
				default :
					throw 'Wrong data type!';
			}
		}

		displayField.metadata = me.metadata;
		me.displayField = displayField = Ext.widget(Ext.apply(displayField, me.getDisplayFieldConfig()));

		me.setTooltip = displayField.setTooltip.bind(displayField);

		return displayField;
	},

	getButtons: function () {

		var me = this,
			width = me.getButtonWidth(),
			height = me.height,
			buttons = [
				me.calculationButton || (me.calculationButton = Ext.widget(
					BC.component.Button.createButtonDetail({
						text: '',
						tooltip: SDBP.i18n.text.component.car.CalculatedFieldBox.button.label.CALCULATION,
						width: width,
						height: height,
						handler: me.onOpenCalculationDialog.bind(me)
					})
				))
			];

		return buttons;
	},

	updateDescriptorData: function (descriptorData) {
		if (Ext.isEmpty(descriptorData)) {
			this.down('bcButton').setHidden(true);
		} else {
			this.down('bcButton').setHidden(false);
		}
	},

	validateFields: function (cmp) {
		var fields = cmp.query('[isFormField]:not([excludeForm])'),
			i = fields && fields.length || 0;
		while (i--) {
			fields[i].validate();
		}
	},

	onOpenCalculationDialog: function () {
		if (Ext.isEmpty(this.getDescriptorData())) {
			BC.utils.MessageUtils.showWarning(SDBP.i18n.text.component.car.CalculatedFieldBox.dialog.warning.NONEDESCRIPTORDATA)
		} else {
			var dlg = this.getCalculationDialog();
			dlg.show();
		}
	},

	getCalculationDialog: function () {
		var me = this,
			parent = me.up(me.getRenderParentSelector());

		if (me.calculationDialog) {
			return me.calculationDialog;
		}

		var historyDialogItems = [];
		historyDialogItems.push({
			xtype: 'box',
			html: me.getDescriptorData().initialValue,
			margin: '2 0',
		});

		me.getDescriptorData().calculationFormulaStepList.forEach((step) => {
			var dialogCalculationFormulaText = '';
			dialogCalculationFormulaText += step.formulaStep;
			if (step.planningParameterCode) {
				var formulaText = '(' + SDBP.i18n.text.component.car.CalculatedFieldBox.dialog.planningParameter.REGEL_ID + ' ' + step.planningParameterCode + ')';
				if (step.planningParameterViewingPermissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
					dialogCalculationFormulaText += BC.utils.LinkUtils.generateLink(formulaText, function () {
						let dlg = null;
						switch (step.planningParameterDefinitionType) {
							case SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.TRANSPORT.name:
								dlg = parent.add({
									xtype: 'sdbpTransportPlanningParameterDetailDialog'
								});
								dlg.initDialog(BC.utils.BehaviorUtils.modes.view, step.planningParameterId);
								break;
							case SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.CORRECTION.name:
								dlg = parent.add({
									xtype: 'sdbpCorrectionPlanningParameterDetailDialog'
								});
								dlg.initDialog(BC.utils.BehaviorUtils.modes.view, step.planningParameterId);
								break;
							case SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.STOCK.name:
								dlg = parent.add({
									xtype: 'sdbpStockPlanningDetailDialog'

								});
								dlg.initDialog(BC.utils.BehaviorUtils.modes.view, step.planningParameterId);
								break;
						}
					})

				} else {
					dialogCalculationFormulaText += formulaText;
				}
			}
			historyDialogItems.push({
				xtype: 'box',
				html: dialogCalculationFormulaText,
				margin: '2 0',
			})
		});

		historyDialogItems.push({
			xtype: 'box',
			style: {
				borderTop: '1px solid black'
			},
			margin: '4 0',
			padding: '2 0',
			html: me.getDescriptorData().resultValue
		});

		return me.historyDialog = parent.add({
				xtype: 'bcDialogWindow',
				title: me.dialogTitle,
				closable: true,
				closeAction: 'hide',
				scrollable: true,
				modal: true,
				constrain: true,
				layout: 'fit',
				maxHeight: 450,
				width: 440,
				items: [
					{
						xtype: 'container',
						style: 'background-color: white;',
						padding: 12,
						items: historyDialogItems
					}
				]
			}
		);
	},

	setValue: function (value) {
		this.displayField.setValue(value);
	},

	updateTooltip: function (tooltip) {
		this.getDisplayField().setTooltip(tooltip);
	},

	updateInconsistentStyle: function (style) {
		var field = this.getDisplayField();
		field.setFieldStyle(style);
	},

	destroyDialog: function (parent, dialog) {
		if (dialog) {
			if (parent) {
				parent.remove(dialog, true);
			} else if (!dialog.isDestroyed) {
				dialog.destroy();
			}
		}
	},

	destroy: function () {
		const me = this,
			parent = me.up(me.getRenderParentSelector());

		me.destroyDialog(parent, me.editorDialog);
		me.destroyDialog(parent, me.historyDialog);

		delete me.editorDialog;
		delete me.historyDialog;

		me.callParent(arguments);
	}
});
