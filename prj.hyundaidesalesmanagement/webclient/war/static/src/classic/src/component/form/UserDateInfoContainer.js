/**
 * User date info container
 *
 * @author jan.milota
 * @since 21.01.2016
 */
Ext.define('HDSM.component.form.UserDateInfoContainer', {
	extend: 'Ext.form.FieldContainer',
	alias: 'widget.hdsmUserDateInfoContainer',

	requires: [
		'BC.i18n',
		'Ext.layout.container.HBox'
	],

	uses: [
		'BC.component.form.DisplayField',
		'BC.utils.DateUtils'
		//'BC.utils.ComponentConstants'
	],

	/**
	 * @cfg {String} fieldLabel - Field label to be used with this container. If blank, default label is used according to the `isChange` config.
	 */
	fieldLabel: undefined,

	/**
	 * @cfg {Object} nameMetadata - metadata to be used for the user name field. Leave blank to use defaults from `CreationModificationMetadataTO`.
	 */
	nameMetadata: undefined,
	/**
	 * @cfg {Object} dateMetadata - metadata to be used for the date field. Leave blank to use defaults from `CreationModificationMetadataTO`.
	 */
	dateMetadata: undefined,
	/**
	 * @cfg {Boolean} isChange - In case the custom metadata are blank, this config decides which default metadata are used (change/create).
	 */
	isChange: true,
	/**
	 * @cfg {Boolean} tooltip - This config decides whether to show tooltip on display fields or not (default to false).
	 */
	tooltip: false,

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	//labelWidth: 130,

	initComponent: function () {

		var me = this,
			isChange = me.isChange;

		me.fieldLabel = me.fieldLabel || (isChange ? BC.i18n.text.common.field.changedBy.LABEL : BC.i18n.text.common.field.createdBy.LABEL);

		me.items = [{
			xtype: 'bcDisplayField',
			hideEmptyLabel: true,
			tooltip: me.tooltip,
			//width: 150,
			//labelWidth: 120,
			metadata: me.nameMetadata
		}, {
			xtype: 'bcDisplayField',
			margin: '0 0 0 5',
			hideEmptyLabel: true,
			tooltip: me.tooltip,
			//width: 140,
			labelWidth: 30,
			renderer: BC.utils.DateUtils.dateRenderer(BC.utils.DateUtils.formats.DATE_TIME),
			metadata: me.dateMetadata
		}];

		me.callParent(arguments);
	}
});