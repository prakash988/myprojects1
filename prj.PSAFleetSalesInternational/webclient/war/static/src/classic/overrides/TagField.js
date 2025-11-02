/**
 * TODO - remove after upgrade of lib-sencha-common-version library to version 7.2.10
 *
 * @author bretislav.kindl
 * @since 27.02.2024
 */
Ext.define('PSAFS.overrides.TagField', {
	override: 'BC.component.form.TagField',

	/**
	 * @param {BC.KeyValueOTO[] | null}value
	 */
	updateValue: function (value) {
		//fix for tagField values not showing, when value is set into tagField with remote store with autoLoad: false
		if(!this.autoLoad){
			this.fixEmptyStoreData(value);
		}
		this.getTagField().setValue(value);
		this.getDisplayField().setValue(value);
	},

	/**
	 * @private
	 * @param {Ext.data.Model/Object/null} value
	 * @return {Ext.data.Model/null/undefined} the value used for the store fix or `undefined` if there is an `emptyStore`
	 */
	fixEmptyStoreData: function (value) {

		var store = this.getTagField().getStore();

		if (store.isEmptyStore) {
			// A `setValue(this.value)` call will have been performed by the time the actual store arrives
			this.value = value;
			value = undefined;
		} else {
			if (this.getTagField().queryMode === 'remote' && !store.isLoaded()) {
				store.insert(0, value);
			}
		}

		return value;
	},

})