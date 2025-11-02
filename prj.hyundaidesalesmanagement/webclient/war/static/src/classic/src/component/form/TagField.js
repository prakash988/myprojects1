/**
 * BC Tag Field
 *
 * @author Vivek.gn
 * @since 08-09-2020
 */
Ext.define('HDSM.component.form.TagField', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.hdsmTagField',

	requires: [
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'Ext.form.FieldContainer',
		'Ext.form.field.Tag',
		'Ext.layout.container.HBox'
	],

	defaultBindProperty: 'value',
	isFormField: true,
	publishes: ['value'],
	twoWayBindable: ['value'],
	margin: 0,

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	config: {

		allowBlank: true,
		/**
		 * @cfg {BC.KeyValueOTO|null} value
		 */
		value: null,

		/**
		 * @cfg {Object} tagField Configuration for the tag field
		 */
		tagField: {
			xtype: 'tagfield',
			forceSelection: false,
			defaultBindProperty: null,
			clearOnSubmit: false,
			value: null,
			delimiter: ':',
			width: '100%',
			displayField: 'text',
			valueField: 'id',
		},

		/**
		 * @cfg {Object} displayField Configuration for the display field
		 */
		displayField: {
			xtype: 'bcDisplayField',
			defaultBindProperty: null,
			isTextNoWrap: false,
			hidden: true,
			flex: 1,
			renderer: function (value) {
				let displayFieldValue = '';

				if (value) {
					for (let i = 0; i < value.length; i++) {
						if (i > 0) {
							displayFieldValue += ', ';
						}
						displayFieldValue += value[i].text;
					}
				}
				return displayFieldValue;
			}
		}
	},

	listeners: {
		afterrender: function () {
			this.resolveAllowBlankAndValidate();
		}
	},

	/**
	 * depends on mode behavior
	 * @private
	 */
	editable: true,

	/**
	 * Errors list
	 * @type {String[]}
	 * @private
	 */
	fieldErrors: [],

	/**
	 * Resets fieldErrors list
	 */
	/*resetFieldErrors() {
			this.fieldErrors = [];
	},*/

	onTagFieldChange: function (thisEl, newValue, oldValue, eOpts) {
		this.setValue(thisEl.getValueRecords());
		this.publishState('value', thisEl.getValueRecords());
	},

	/**
	 * Adds error to fieldErrors list
	 * @param {String}error
	 */
	setFieldError: function (error) {
		this.getTagField().setActiveError(error);
		this.fieldErrors.push(error);
	},

	/**
	 * Get list of errors from fieldError
	 * @returns {String[]}
	 */
	getFieldErrors: function () {
		return this.fieldErrors;
	},

	updateBehavior: function (behavior) {
		var me = this;

		if (!me.isConfiguring && this.rendered) {
			this.editable = BC.utils.BehaviorUtils.isEnabled(Ext.isObject(behavior) ? behavior.name : behavior);
			this.toggleToView(!this.editable);
			this.callParent(arguments);
		} else {
			this.config.tagField.behavior = behavior;
		}
	},

	initComponent: function () {
		this.items = [this.getTagField(), this.getDisplayField()];
		this.callParent(arguments);
		this.validate();
	},

	/**
	 * @private
	 */
	applyValue: function (newValue) {
		var ValueData = [];
		if (newValue) {
			for (var i = 0; i < newValue.length; i++) {
				if (!Ext.isEmpty(newValue[i])) {
					data = newValue[i].data ? newValue[i].data : newValue[i];
					if (data.hasOwnProperty("id") && data.hasOwnProperty("text")) {
						if (!Ext.isEmpty(data.id) && !Ext.isEmpty(data.text)) {
							ValueData.push(data);
						}
					}
				}
			}
		}
		return Ext.isEmpty(ValueData) ? null : ValueData;
	},

	/**
	 * @param {BC.KeyValueOTO[] | null}value
	 */
	updateValue: function (value) {
		this.getTagField().setValue(value);
		this.getDisplayField().setValue(value);
	},

	/**
	 * @protected
	 */
	applyTagField: function (newTagField, oldTagField) {
		var me = this,
			listeners = {
				change: {
					fn: me.onTagFieldChange,
					scope: me
				}
			};

		if (!newTagField.isComponent) {
			newTagField = Ext.widget(newTagField);
			newTagField.on(listeners);
		}

		if (oldTagField) {
			oldTagField.un(listeners);
		}

		return newTagField;
	},

	/**
	 * @protected
	 */
	applyDisplayField: function (newDisplayField) {
		if (!newDisplayField.isComponent) {
			newDisplayField = Ext.widget(newDisplayField);
		}

		return newDisplayField;
	},

	/**
	 * Toggles the view [tag field, label+ remove button]
	 * @private
	 * @param {boolean} isView 'true' = label and remove button are visible (tag field is hidden)
	 */
	toggleToView: function (isView) {
		var tagField = this.getTagField();
		this.validate();
		tagField.setHidden(isView);
		this.getDisplayField().setHidden(!(isView));

	},

	/**
	 * @link Ext.form.field.Field#markInvalid
	 */
	markInvalid: function (errors) {
		this.getTagField().markInvalid(errors);
	},

	/**
	 * Validates the field and distributes the errors to the inner field
	 */
	validate: function () {
		var me = this,
			tagField = me.getTagField();

		if (me.isDisabled() || me.isHidden()) {
			return true;
		}

		tagField.validate();
		// If we are in configuration and not validating any values, skip out of here
		if (me.isConfiguring && me.validateOnInit === 'none') {
			return true;
		}

		if (!Ext.isEmpty(me.getValue())) {
			return true;
		}

		if (!Ext.isEmpty(tagField.getActiveErrors()) || !Ext.isEmpty(me.getFieldErrors())) {
			var allErrors = me.getFieldErrors().concat(tagField.getActiveErrors());
			tagField.markInvalid(allErrors);
			return false;
		}

		return true;
	},


	/**
	 * @param {boolean} newValue
	 */
	updateAllowBlank: function (newValue) {
		var me = this;

		if (!this.getTagField().isConfiguring) {
			this.getTagField().allowBlank = newValue;
			if (me.rendered) {
				me.resolveAllowBlankAndValidate();
			}
		} else {
			this.config.tagField.allowBlank = newValue;
		}
	},

	/**
	 * @private
	 */
	reset: function () {
		var tagField = this.getTagField();
		tagField.unsetActiveError();
		tagField.clearInvalid();
		tagField.setRawValue("");
		tagField.reset();
		this.getDisplayField().reset();
		this.setValue(null);
		this.validate();
	},

	/**
	 * Distributes a validation request to both inner fields
	 * @link Ext.form.field.Field#isValid
	 * @returns {*|boolean}
	 */
	isValid: function () {
		return this.getTagField().disabled || Ext.isEmpty(this.getTagField().getErrors());
	},

	/**
	 * Evaluates this "field's" dirtiness
	 * @return {boolean}
	 */
	isDirty: function () {
		return this.getTagField().isDirty();
	},

	resolveAllowBlankAndValidate: function () {
		var me = this,
			fieldLabel = this.fieldLabel,
			behavior = this.behavior;

		if (me.behavior) {
			if (behavior.disabled === true) {
				me.labelTextEl.dom.innerHTML = "<span >" + fieldLabel + ':' + "</span>";

			} else if (behavior.disabled === false) {
				if (me.getTagField().allowBlank === true) {
					me.labelTextEl.dom.innerHTML = "<span >" + fieldLabel + ':' + "</span>";
				} else {
					me.labelTextEl.dom.innerHTML = "<span>" + fieldLabel + ':' + "<span style='color: rgb(255,0,0); padding-left: 2px;'>*</span></span>"
				}
			}
		} else if (me.disabled === true) {
			me.labelTextEl.dom.innerHTML = "<span >" + fieldLabel + ':' + "</span>";
		} else {
			if (me.getTagField().allowBlank === false) {
				me.labelTextEl.dom.innerHTML = "<span>" + fieldLabel + ':' + "<span style='color: rgb(255,0,0); padding-left: 2px;'>*</span></span>"
			} else {
				me.labelTextEl.dom.innerHTML = "<span >" + fieldLabel + ':' + "</span>";
			}
		}
		me.validate();
	}

});
