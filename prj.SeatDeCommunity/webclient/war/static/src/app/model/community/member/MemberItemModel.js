/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.member.MemberItemModel', {
	extend: 'SDSC.modelGen.community.member.MemberItemOTOModel',

	requires: [
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'member/' + Ext.util.Base64.encode(Ext.JSON.encode({ memberId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.member.MemberInfoOTOModel.metadata.memberId.name
});