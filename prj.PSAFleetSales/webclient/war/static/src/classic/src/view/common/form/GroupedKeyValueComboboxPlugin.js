/**
 * GroupedComboboxPlugin
 *
 * @author Sreeraj Rajappan
 * @since 01-03-2018
 */
Ext.define('PSAFS.view.common.form.GroupedKeyValueComboboxPlugin', {
	extend: 'Ext.AbstractPlugin',
	alias: 'plugin.psafsGroupedKeyValueComboboxPlugin',

	requires: [
		'BC.modelGen.GroupedKeyValueOTOModel'
	],

	config: {
		/**
		 * @cfg {String} groupCls The css class of the grouped item.
		 */
		groupCls: undefined,
		/**
		 * @cfg {String} groupField, it defines the field-name a data records that hold a group condition.
		 */
		groupField: BC.modelGen.GroupedKeyValueOTOModel.metadata.groupName.name
	},

	/**
	 * @cfg {Boolean} isStructuredValue Indicates whether value is structured or no.
	 */
	isStructuredValue: true,

	init: function (cmp) {

		var me = this,
			fGroupItemOTO = BC.modelGen.GroupedKeyValueOTOModel.metadata,
			cmpStore = cmp.getStore();

		me.setCmp(cmp);
		cmpStore.getProxy().setModel(BC.modelGen.GroupedKeyValueOTOModel);

		if(Ext.isEmpty(me.groupCls)){
			me.setGroupCls('psafs-grouped-items-title');
		}

		cmp.isStructuredValue = me.isStructuredValue;
		cmp.displayField = fGroupItemOTO.text.name;
		cmp.valueField = fGroupItemOTO.id.name;

		// Template for display value.
		//override original displayTpl, because the displayField was changed and displayTpl is initialized in the initComponent. We do not have option to influence this template else way.
		cmp.displayTpl = new Ext.XTemplate('<tpl for=".">' + '{[typeof values === "string" ? values : values["' + cmp.displayField + '"]]}'
			+ '<tpl if="xindex < xcount">' + cmp.delimiter + '</tpl>' + '</tpl>');

		// Grouped items template
		var template = Ext.String.format('<tpl for="."><tpl if="this.isUniqueGroupName({0}, xindex - 1, parent)">' + '<div class="'
			+ me.getGroupCls() + '">{{0}}</div></tpl>' + '<div class="x-boundlist-item">{{1}}</div></tpl>',
			me.getGroupField(), cmp.displayField);

		cmp.tpl = new Ext.XTemplate(template, {

			/**
			 * Indicates whether grouped items has unique name or no
			 *
			 * @return {Boolean} <code>true</code> if grouped items has unique name; otherwise <code>false</code>
			 */
			isUniqueGroupName: function (groupName, currentIndex, items) {

				if (currentIndex === 0) {
					return true;
				}

				var previousGroupName = items[currentIndex - 1][fGroupItemOTO.groupName.name];

				return groupName !== previousGroupName
			}
		});
	}
});
