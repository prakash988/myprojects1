/**
 * Filter component for mandant column
 *
 * @author bretislav.kindl
 * @since 26.10.2022
 */
Ext.define('PSAFS.component.grid.filter.MandantColumnFilter', {
	extend: 'BC.component.form.KeyValueCombo',
	alias: 'widget.bcMandantColumnFilter',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore'
	],

	config: {
		storeLoadUrl: null
	},

	operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
	matchFieldWidth: false,

	store: {
		type: 'bcKeyValueStore',
		addEmptyValue: true
	},

	listConfig: {
		minWidth: 140
	},

	initComponent: function (){
		var me = this,
			store = me.store;

		if(me.getStoreLoadUrl() && !me.rendered){
			store.url = me.getStoreLoadUrl();
		}

		this.callParent();
	}

});