/**
 * Versionable Edit Box
 *
 * @author jan.milota
 * @since 02.11.2015
 */
Ext.define('SDBP.component.car.VersionableEditBox', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.sdrpVersionableEditBox',

	mixins: {
		fieldMixin: 'Ext.form.field.Field',
		metadataMixin: 'BC.component.form.mixin.FieldMetadataMixin'
	},

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.RecordUtils',
		'Ext.layout.container.HBox',
		'SDBP.i18n',
		'SDBP.modelGen.common.ValueHistoryOTOModel'
	],

	uses: [
		'BC.component.Button',
		'BC.component.DialogWindow',
		'BC.component.form.FormPanel',
		'BC.component.grid.GridPanel',
		'BC.data.Store',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'Ext.util.Format',
		'Ext.util.Format',
		'SDBP.component.car.ValueDescriptionEditor'
	],

	config: {
		lockable: false,
		locked: undefined,
		allowBlank: true,
		requireChangeComment: true,
		forceRequireChangeComment: false,
		buttonWidth: 25,
		displayFieldConfig: {},
		historyGridConfig: {},
		historyData: undefined,
		editorConfig: {},
		editingPermissionLevel: undefined,
		tooltip: undefined,
		inconsistentStyle: undefined,
		renderParentSelector: 'bcSlaveTab'
	},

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
	historyDialog: undefined,
	/**
	 * @private
	 * @readonly
	 * @property
	 */
	editorDialog: undefined,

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
				case 'Boolean' :
					displayField.xtype = 'bcBooleanIconDisplayField';
					break;
				default :
					throw 'Wrong data type!';
			}
		}

		displayField.metadata = me.metadata;
		me.displayField = displayField = Ext.widget(Ext.apply(displayField, me.getDisplayFieldConfig()));

		me.setTooltip = displayField.setTooltip.bind(displayField);
		displayField.getSubmitData = Ext.emptyFn;

		return displayField;
	},

	getButtons: function () {

		var me = this,
			width = me.getButtonWidth(),
			height = me.height,
			buttons = [
				me.editButton || (me.editButton = Ext.widget(
					BC.component.Button.createButtonEdit({
						text: '',
						tooltip: BC.i18n.text.common.btn.edit.LABEL,
						width: width,
						height: height,
						margin: '0 5 0 0',
						handler: me.onOpenEditor.bind(me)
					})
				)),
				me.historyButton || (me.historyButton = Ext.widget(
					BC.component.Button.createButtonDetail({
						text: '',
						tooltip: SDBP.i18n.text.component.car.VersionableEditBox.button.label.HISTORY,
						width: width,
						height: height,
						handler: me.onOpenHistory.bind(me)
					})
				))
			];

		if (me.getLockable()) {
			buttons.push(
				me.lockCheckbox || (me.lockCheckbox = Ext.widget({
					xtype: 'checkbox',
					ui: 'bcLockCheckbox',
					margin: '0 3 0 3',
					submitValue: false,
					listeners: {
						change: function (cmp, value) {
							me.onLockedChange(!!value);
						}
					}
				}))
			);
		}

		return buttons;
	},

	onOpenEditor: function () {
		var dlg = this.getEditorDialog();
		dlg.setValue(this.displayField.getValue());
		dlg.show();
	},

	getEditorDialog: function () {

		var me = this;

		if (me.editorDialog) {
			return me.editorDialog;
		}

		var parent = me.up(me.getRenderParentSelector()),
			editor = me.createEditor(),
			dlg = me.editorDialog = parent.add({
					xtype: 'bcDialogWindow',
					title: me.getFieldLabel() + ' - ' + BC.i18n.text.common.btn.edit.LABEL,
					closable: false,
					closeAction: 'hide',
					modal: true,
					constrain: true,
					layout: 'fit',
					items: [{
						xtype: 'bcFormPanel',
						bodyStyle: 'background-color: #F1F1F1;',
						items: [editor],
						buttons: [
							'->',
							BC.component.Button.createButtonSave({
								formBind: true,
								handler: function () {
									if (this.up('bcFormPanel').isValid()) {
										var value = editor.getValue(),
											displayValue = editor.getRawValue();

										me.displayField.setValue(displayValue);
										dlg.hide();
										me.fireEvent('valuechanged', value)
									}
								}
							}),
							BC.component.Button.createButtonClose({
								handler: function () {
									dlg.hide();
								}
							})]
					}],
					listeners: {
						show: function () {
							editor.descriptionEditor.setValue(null);
							me.validateFields(editor);
						}
					},
					setValue: function (value) {
						editor.valueEditor.setValue(value);
						editor.valueRadioButton.setValue(true);
						editor.deltaEditor.setValue(null);
						editor.deltaRadioButton.setValue(false);
						editor.valueEditor.validate();

						if (me.dataType === 'BCiKeyValueOTO') {
							editor.originalValue = value ? value.text : "";
						} else {
							editor.originalValue = editor.valueEditor.getRawValue();
						}
						me.validateFields(editor);
					},
					getValue: function () {
						return editor.getValue();
					}
				}
			);

		return dlg;
	},

	createEditor: function () {
		var me = this,
			editor = new SDBP.component.car.ValueDescriptionEditor(Ext.Object.merge({
				addEmptyLine: false,
				requireChangeComment: me.getRequireChangeComment(),
				dataType: me.dataType,
				submitValue: false,
				labelWidth: 80,
				valueEditorConfig: {
					allowBlank: me.getAllowBlank(),
					width: 200,
					listeners: {
						change: function () {
							me.validateFields(editor);
						}
					},
					getErrors: function (value) {
						return editor.originalValue == value
							? [SDBP.i18n.text.component.car.VersionableEditBox.error.FIELD_NOT_CHANGED]
							: [];
					}
				},
				deltaEditorConfig: {
					width: 200
				},
				descriptionEditorConfig: {
					width: 300,
					height: 80,
					getErrors: function (value) {
						return Ext.isEmpty(value) && (me.forceRequireChangeComment || editor.valueEditor.getValue() == false)
							? [BC.i18n.text.common.common.required.TEXT]
							: [];
					}
				}
			}, me.getEditorConfig()));

		return editor;
	},

	validateFields: function (cmp) {
		var fields = cmp.query('[isFormField]:not([excludeForm])'),
			i = fields && fields.length || 0;
		while (i--) {
			fields[i].validate();
		}
	},

	onOpenHistory: function () {
		var dlg = this.getHistoryDialog();
		dlg.show();
	},

	getHistoryDialog: function () {
		var me = this;

		if (me.historyDialog) {
			return me.historyDialog;
		}

		var fValueHistoryOTO = SDBP.modelGen.common.ValueHistoryOTOModel.metadata,
			parent = me.up(me.getRenderParentSelector()),
			getCol = BC.utils.ClassicGridUtils.getColumnByType,
			modelFields = Ext.clone(fValueHistoryOTO),
			valueColumn = {
				text: SDBP.i18n.text.component.car.VersionableEditBox.column.VALUE,
				metadata: fValueHistoryOTO.value,
				width: 80
			},
			requireChangeComment = me.getRequireChangeComment(),
			descColWidth = 200,
			columns = [],
			modelName, historyStore;

		modelFields[fValueHistoryOTO.value.name].dataType = me.dataType;

		switch (me.dataType) {
			case 'Date' :
				valueColumn.xtype = 'datecolumn';
				modelName = 'SDBP.common.DateValueHistoryOTO';
				break;
			case 'String' :
				modelName = 'SDBP.common.StringValueHistoryOTO';
				break;
			case 'Boolean' :
				valueColumn.xtype = 'bcBooleanIconColumn';
				modelName = 'SDBP.common.BooleanValueHistoryOTO';
				break;
			case 'BCiKeyValueOTO':
				modelName = 'SDBP.common.DataIdValueHistoryOTO';
				break;
			default :
				throw 'Wrong data type!';
		}

		historyStore = new BC.data.Store({
			mode: 'local',
			model: BC.utils.RecordUtils.createModelFromFields(modelName, modelFields, fValueHistoryOTO.valueHistoryId.name)
		});

		columns.push(getCol(valueColumn));

		if (requireChangeComment) {
			columns.push(
				getCol({
					text: SDBP.i18n.text.component.car.VersionableEditBox.column.label.DESCRIPTION,
					metadata: fValueHistoryOTO.description,
					flex: 1,
					renderer: function (value, metaData) {
						metaData.tdAttr = 'data-qtip="' + value + '"';
						return value;
					}
				})
			);
		}

		columns.push(
			getCol({
				text: SDBP.i18n.text.component.car.VersionableEditBox.column.label.VALUECHANGEDAT,
				metadata: fValueHistoryOTO.valueChangedAt,
				format: BC.utils.ComponentConstants.dateFormat.dateTime,
				width: 120
			}),
			getCol({
				text: SDBP.i18n.text.component.car.VersionableEditBox.column.label.VALUECHANGEDBYUSERNAME,
				metadata: fValueHistoryOTO.valueChangedByUserName,
				width: 150
			}),
			getCol({
				text: SDBP.i18n.text.component.car.VersionableEditBox.column.label.VALUECHANGETYPE,
				metadata: fValueHistoryOTO.valueChangeType,
				width: 100
			}));

		return me.historyDialog = parent.add({
				xtype: 'bcDialogWindow',
				title: me.fieldLabel + ' - ' + SDBP.i18n.text.component.car.VersionableEditBox.button.label.HISTORY,
				closable: true,
				closeAction: 'hide',
				modal: true,
				constrain: true,
				layout: 'fit',
				items: [Ext.apply({
					xtype: 'bcGridPanel',
					gridConfig: null,
					height: 200,
					width: requireChangeComment ? 690 : (690 - descColWidth),
					store: historyStore,
					sortableColumns: false,
					columns: columns
				}, me.getHistoryGridConfig())],
				setHistoryData: function (data) {
					historyStore.removeAll();
					historyStore.loadRawData(data);
				}
			}
		);
	},

	onLockedChange: function (locked) {
		this.editButton.setDisabled(locked);
	},

	setValue: function (value) {
		this.displayField.setValue(value);
	},

	getValue: function () {
		// Only return the value if it has been modified somehow
		return this.editorDialog && this.editorDialog.getValue() || null;
	},

	getSubmitData: function () {
		var me = this,
			data = null;
		if (me.submitValue && !me.disabled) {
			data = {};
			data[me.getName()] = Ext.JSON.encode(me.getValue());
		}
		return data;
	},

	applyLocked: function (locked) {

		// `boolean` is a reserved word in Sencha production build
		locked = Ext.util.Format['boolean'](locked);
		if (this.getLockable()) {
			// Init the buttons
			this.getButtons();
			this.lockCheckbox.setValue(locked);
		}

		return locked;
	},

	updateEditingPermissionLevel: function (permissionLevel) {

		if (Ext.isEmpty(permissionLevel)) {
			return;
		}

		var me = this,
			lockable = me.getLockable(),
			cPermissionLevel = BC.EnumMetadata.permissionLevel.constants,
			hidden = cPermissionLevel.HIDDEN.name === permissionLevel,
			disabled = cPermissionLevel.ENABLED.name !== permissionLevel;

		// Init buttons
		me.getButtons();

		if (hidden) {
			if (lockable) {
				me.lockCheckbox.hide();
			}
			me.editButton.hide();
		} else {
			me.editButton.show();
			if (lockable) {
				me.setLocked(true);
				me.lockCheckbox.setHidden(disabled);
			} else {
				me.editButton.setDisabled(disabled);
			}
		}
	},

	updateHistoryData: function (data) {
		if (data && data.length) {
			this.getHistoryDialog().setHistoryData(data);
		}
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
		var me = this,
			parent = me.up(me.getRenderParentSelector());

		me.destroyDialog(parent, me.editorDialog);
		me.destroyDialog(parent, me.historyDialog);

		delete me.editorDialog;
		delete me.historyDialog;

		me.callParent(arguments);
	}
});