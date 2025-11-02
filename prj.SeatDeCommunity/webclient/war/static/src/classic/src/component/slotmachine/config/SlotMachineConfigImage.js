/**
 * Slot Machine Config Image
 * - Component allowing to upload and download image immediately
 * - Optionally can have "Title" - the text field to provide own name for the image
 * - It works as one form field
 * - The value is {@link SDSC.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTO}
 *             or {@link SDSC.lottery.slotmachine.config.SlotMachineImageKeyValueOTO}   (contains "titleField" field)
 *
 * - It shows info/description about image in the tooltip
 *
 * @author petr.darbujan
 * @since 31.10.2017
 */
Ext.define('SDSC.component.slotmachine.config.SlotMachineConfigImage', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.sdscSlotMachineConfigImage',

	mixins: ['BC.component.form.mixin.FieldMetadataMixin'],

	requires: [
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'Ext.button.Button',
		'Ext.form.field.Display',
		'Ext.form.field.File',
		'Ext.form.field.Text',
		'Ext.layout.container.HBox'
	],

	uses: [
		'BC.utils.ResourceUtils'
	],

	defaultBindProperty: 'value',
	isFormField: true,
	publishes: ['value'],
	twoWayBindable: ['value'],
	margin: 0,
	height: 42,

	config: {

		/**
		 *  @cfg {SDSC.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTO/SDSC.lottery.slotmachine.config.SlotMachineImageKeyValueOTO} value
		 */
		value: {
			id: null,
			text: '',
			title: ''
		},

		/**
		 *  @cfg {String} name - form field name
		 */
		name: undefined,

		/**
		 *  @cfg {String} url - where the image will be uploaded (There is only one url for whole Slot machine configuration module
		 */
		url: 'slotMachineConfig/uploadSlotMachineImage.json',

		/**
		 * Define whether the image title field will be shown
		 * It is connected with the value data type:
		 *    false ... {@link SDSC.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTO}
		 *    true  ... {@link SDSC.lottery.slotmachine.config.SlotMachineImageKeyValueOTO}
		 *  @cfg {boolean} showTitleField
		 */
		showTitleField: false,

		/**
		 *  @cfg {Ext.form.field.Text} titleField
		 */
		titleField: {
			xtype: 'textfield',
			defaultBindProperty: null,
			hidden: true,
			//height: 32,
			margin: '0 8 10 0',
			width: 160
		},

		/**
		 * This fileField configuration is designed only for fine-tuning of the fileField that will be created by this component
		 * Typically we want add the validation or style
		 * @cfg {Object} fileField
		 */
		fileField: {
			xtype: 'fileuploadfield',
			// fileField itself should not be part of form itself because its state is handled by SlotMachineConfigImage component
			isFormField: false,
			defaultBindProperty: null,
			clearOnSubmit: false,
			invalidCls: 'slotMachineConfigImageInvalid',
			hidden: true,
			name: 'document',
			flex: 1
		},

		/**
		 * @cfg {Object} displayField Configuration for the display field
		 */
		displayField: {
			xtype: 'displayfield',
			defaultBindProperty: null,
			height: 22,
			hidden: false,
			flex: 1
		},

		/**
		 * @cfg {Object} removeButton Configuration for the button responsible for document removal
		 */
		removeButton: {
			xtype: 'button',
			iconCls: 'fa fa-trash',
			hidden: true,
			margin: '0 0 10 0',
			width: 25,
			height: 22
		},

		infoField: {
			xtype: 'bcDisplayField',
			baseBodyCls: 'fa fa-info-circle',
			defaultBindProperty: null,
			width: 10,
			margin: '0 0 0 6'
		},

		/**
		 * If the value.id is known and property "downloadAllowed" is true then
		 * The the file-name (display field) is a link-styled
		 * After the click on lik the component fires "download" event
		 * @cfg {boolean} downloadAllowed
		 */
		downloadAllowed: false,

		/**
		 * xtype of or query for a parent component that should be masked while the image is being uploaded
		 * @cfg {String} maskCmp - default parent modeHolder
		 */
		maskCmp: 'component[modeHolder=true]'
	},

	/**
	 * @returns {SDSC.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTO/SDSC.lottery.slotmachine.config.SlotMachineImageKeyValueOTO}
	 */
	getValue: function () {
		return this.value;
	},

	/**
	 * @protected
	 */
	applyTitleField: function (newField) {
		var me = this,
			listeners = {
				change: function () {
					me.onTitleFieldChange.apply(me, arguments);
				}
			};
		if (!newField.isComponent) {
			newField = Ext.widget(newField);
		}
		newField.on(listeners);
		return newField;
	},

	/**
	 * @protected
	 */
	applyFileField: function (newFileField, oldFileField) {

		var me = this,
			listeners = {
				change: function () {
					me.onFileFieldChange.apply(me, arguments);
				}
			};

		if (!newFileField.isComponent) {
			newFileField = Ext.apply({
				//The "fileuploadfield" has problem with recreating of input, I don't know why.
				// Fix: Input is restored instead of recreated. So we need additional reset logic for clearing the input.
				reset: me.resetFileField.bind(me)
				//setValue: me.setFileFieldValue.bind(me)
			}, newFileField);

			newFileField = Ext.widget(newFileField);
			newFileField.on(listeners);
		}

		if (oldFileField) {
			oldFileField.un(listeners);
		}

		return newFileField;
	},


	/**
	 * @protected
	 */
	applyDisplayField: function (newDisplayField) {
		var me = this,
			listeners = {
				afterrender: function (component) {
					component.getEl().on('click', function () {
						me.onDisplayFieldClick.apply(me, arguments);
					});
				}
			};

		if (!newDisplayField.isComponent) {
			newDisplayField = Ext.widget(newDisplayField);
		}

		newDisplayField.on(listeners);

		return newDisplayField;
	},

	/**
	 * @protected
	 */
	applyRemoveButton: function (newRemoveButton, oldRemoveButton) {

		var me = this,
			listeners = {
				click: function () {
					me.btnRemoveClick.apply(me, arguments);
				}
			};
		if (!newRemoveButton.isComponent) {
			newRemoveButton = Ext.widget(newRemoveButton);
			newRemoveButton.on(listeners);
		}

		if (oldRemoveButton) {
			oldRemoveButton.un(listeners);
		}

		return newRemoveButton;
	},

	/**
	 * @protected
	 */
	applyInfoField: function (newField) {
		if (!newField.isComponent) {
			newField = Ext.widget(newField);
		}
		return newField;
	},

	updateShowTitleField: function (showTitleField) {
		//if (this.rendered) {
		(showTitleField)
			? this.getTitleField().show()
			: this.getTitleField().hide();
		//}
	},

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	/**
	 * depends on mode behavior
	 * @private
	 */
	editable: true,

	listeners: {
		afterswitchmode: function (mode) {
			var me = this;

			// enable image download in view mode
			this.setDisabled(false);

			if (!Ext.isEmpty(me.modeBehavior)) {
				me.editable = me.modeBehavior[mode].name === 'ENABLED';
				if (!me.editable) {
					me.toggleToView(true);  //view (not editable)
					return;
				}
				if (Ext.isObject(this.getValue()) ? this.getValue().id : this.getValue()) {
					me.toggleToView(true);  //view
				} else {
					me.toggleToView(!me.editable);
				}
			}

			if (this.getMode() === BC.utils.BehaviorUtils.modes.edit || this.getMode() === BC.utils.BehaviorUtils.modes.create) {
				this.resetFileField();
			}
		}
	},

	initComponent: function () {
		this.items = [this.getTitleField(), this.getFileField(), this.getDisplayField(), this.getRemoveButton(), this.getInfoField()];
		this.name = Ext.isObject(this.submitMetadata) ? this.submitMetadata.name : Ext.isObject(this.metadata) ? this.metadata.name : undefined;
		this.callParent(arguments);
	},

	/**
	 * @private
	 */
	fileChanged: false,

	applyValue: function (value) {
		if (value && !Ext.isObject(value)) {
			throw 'SlotMachineConfigImage[' + this.getName() + ']: the value has to be object! value=' + value;
		}

		return value;
	},

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTO/SDSC.lottery.slotmachine.config.SlotMachineImageKeyValueOTO} value
	 */
	updateValue: function (value) {
		this.getFileField().setValue(value ? value.text : '');
		this.getDisplayField().setValue(value ? value.text : '');
		if (value && value.id === null){
			this.resetFileField();
		}

		(value && value.id && this.getDownloadAllowed())
			? this.getDisplayField().setFieldStyle('cursor: pointer; text-decoration: underline')
			: this.getDisplayField().setFieldStyle('cursor: default;  text-decoration: none');
		if (this.getShowTitleField()) {
			this.getTitleField().setValue(value ? value.title : '');
		}
		Ext.isObject(value)
			? this.getInfoField().setTooltip(value.fieldDescription + '<br>' + value.imageInfo)
			: this.getInfoField().setTooltip(value || '');
	},

	/**
	 * @private
	 * @param {Object} value
	 */
	setFileFieldValue: function (value) {
		if (Ext.isObject(value)) {
			(value.id && this.getDownloadAllowed())
				? this.getDisplayField().setFieldStyle('cursor: pointer; text-decoration: underline')
				: this.getDisplayField().setFieldStyle('cursor: default;  text-decoration: none');
			this.getDisplayField().setValue(value.text);
			this.toggleToView(true);
		} else {
			this.getDisplayField().setValue('');
			this.toggleToView(false);
		}
	},


	resetFileField: function () {
		var fileField = this.getFileField();
		Ext.form.field.File.prototype.reset.apply(fileField, arguments);
		if (Ext.isDefined(fileField.inputEl)) {
			fileField.inputEl.dom.value = '';
		}
		// Reset the underlying value if we're clearing it
		Ext.form.field.File.superclass.setValue.call(fileField, null);
	},

	/**
	 * @private
	 * @param {Ext.form.field.File} fileField
	 */
	onFileFieldChange: function (fileField) {
		if (!fileField.isValid()) {
			return;
		}
		this.fileChanged = true;
		this.doImageUpload();
	},

	onTitleFieldChange: function (field, newValue) {
		if (field.hasFocus) {
			this.getValue().title = newValue;
		}
	},

	onDisplayFieldClick: function () {
		var value = this.getValue();

		if (this.getDownloadAllowed() && value && value.id) {
			BC.utils.ResourceUtils.downloadDocument(
				'system/readImage.downmedia',
				{
					imageId: value.id,
					imageType: SDSC.EnumMetadata.resource.ImageType.constants.ORIGINAL.name
				},
				true
			);
		}
	},

	/**
	 * toggles the view [file upload field, label+ remove button]
	 * @private
	 * @param {boolean} isView 'true' = label and remove button are visible (file upload field is hidden)
	 * @param {boolean} [resetFileField]
	 */
	toggleToView: function (isView, resetFileField) {

		var isBtnRemoveVisible = this.editable && isView,
			fileField = this.getFileField();

		this.getRemoveButton().setHidden(!isBtnRemoveVisible);
		fileField.setHidden(isView);
		this.getDisplayField().setHidden(!isView);
		this.getInfoField().setVisible(this.editable);

		if (resetFileField) {
			fileField.reset();
		}
	},

	/**
	 *  @private
	 */
	btnRemoveClick: function () {
		var fileField = this.getFileField();

		fileField.reset();
		this.getValue().id = null;
		this.getValue().text = '';
		this.toggleToView(false, true);
		this.validate();
	},

	doImageUpload: function () {
		var me = this;

		if (!me.getFileField().fileInputEl.dom.files[0]) {
			me.getValue().id = null;
			me.getValue().text = null;
			return;
		}

		me.getMaskCmp().setLoading(true);

		BC.utils.RequestUtils
			.uploadFile(
				me.getFileField().fileInputEl.dom.files[0],
				'image',
				me.getUrl(),
				BC.utils.RequestUtils.encodeRequestParams({
					fieldType: me.getValue().fieldType
				}),
				function (result) {
					if (!result.success && result.responseType === 'WARNING' && result.msg) {
						me.getValue().id = null;
						me.getValue().text = '';
						me.getValue().imageInfo = '';
						me.resetFileField();
						me.updateValue(me.getValue());
						me.markInvalid(result.msg);
					}
				}
			)
			.then(function (result) {
				/** @type {SDSC.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTO/SDSC.lottery.slotmachine.config.SlotMachineImageKeyValueOTO} */
				var data = result.data;

				if (result.success && data) {
					if (me.getShowTitleField()) {
						data.title = me.getValue().title;  //we need to backup the title
						data.slotMachineImageId = me.getValue().slotMachineImageId;  //we need to backup the slotMachine
					}
					me.setValue(data);
				}
				me.getMaskCmp().setLoading(false);
				me.validate();
			}, me.getMaskCmp().setLoading.bind(me.getMaskCmp(), false))
			.done();
	},


	getMaskCmp: function () {
		if (Ext.isString(this.maskCmp)) {
			var cmp = this.up(this.maskCmp);
			if (!cmp) {
				throw 'SlotMachineConfigImage: No parent component found for query: ' + this.maskCmp;
			}
			this.setMaskCmp(cmp)
		}
		return this.maskCmp;
	},

	destroy: function () {
		this.maskCmp = null;
	},

	updateDisabled: function (disabled) {
		var a = disabled;
	},


	// ==================================================================================

	/**
	 * Distributes a validation request to both inner fields
	 * @link Ext.form.field.Field#isValid
	 * @returns {*|boolean}
	 */
	isValid: function () {
		return this.getFileField().disabled || Ext.isEmpty(this.getFileField().getErrors());
	},

	/**
	 * Evaluates this "field's" dirtiness
	 * @return {boolean}
	 */
	isDirty: function () {
		return this.getFileField().isDirty(); //|| this.getHiddenField().isDirty();
	},

	/**
	 * Distributes a "markInvalid" request to both inner fields
	 * @link Ext.form.field.Field#markInvalid
	 */
	markInvalid: function (errors) {
		this.getFileField().markInvalid(errors);
	},

	/**
	 * Evaluate component validity
	 * @link Ext.form.field.Field#validate
	 */
	validate: function () {
		return this.getFileField().validate() || (this.getValue().id && this.getValue().text);
	},

	isFileUpload: function () {
		return false;
	},

	getSubmitData: function () {
		var data = {};
		data[this.getName()] = '' + this.getValue().id;
		return data;
	},

	getSubmitValue: function () {
		return this.getValue().id;
	}
});