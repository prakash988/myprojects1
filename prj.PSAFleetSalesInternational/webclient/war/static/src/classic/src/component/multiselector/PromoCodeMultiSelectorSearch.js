/**
 * PromoCode MultiSelector Search
 *
 * User can not remove/deselect a specific item if it is not allowed -> promoCodeDeletionPermissionLevel
 *
 * @author Vivek.gn
 * @since 17-03-2021
 */
Ext.define('PSAFS.component.multiselector.PromoCodeMultiSelectorSearch', {
	extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.psafsPromoCodeMultiSelectorSearch',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.selection.CheckboxModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.modelGen.KeyValueOTOModel',
		'PSAFS.modelGen.protocol.base.ProtocolPromoCodeOTOModel'
	],

	field: BC.modelGen.KeyValueOTOModel.metadata.text.name,

	makeItems: function () {
		return [{
			xtype: 'grid',
			reference: 'searchGrid',
			selModel: {
				type: 'checkboxmodel',
				pruneRemoved: false,
				listeners: {
					beforedeselect: function (component, record) {
						if (record) {
							const promoCodeDeletionPermission = record.get(PSAFS.modelGen.protocol.base.ProtocolPromoCodeOTOModel.metadata.promoCodeDeletionPermissionLevel.name);
							if (promoCodeDeletionPermission === BC.EnumMetadata.permissionLevel.constants.DISABLED.name || promoCodeDeletionPermission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name) {
								return false;	// the deselection is cancelled when user do not have a permission fot it
							}
						}
						return true;
					},
					selectionchange: 'onSelectionChange'
				},
				renderer: function (value, metaData, record, rowIndex, colIndex, store, view) {
					return (record.getData().promoCodeDeletionPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name)
						? this.defaultRenderer()
						: '';
				}
			},
			trailingBufferZone: 2,
			leadingBufferZone: 2,
			viewConfig: {
				deferEmptyText: false,
				emptyText: this.getEmptyText()
			}
		}];
	}

});