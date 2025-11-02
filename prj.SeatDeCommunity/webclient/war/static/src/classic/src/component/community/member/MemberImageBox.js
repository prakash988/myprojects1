/**
 * Member image box.
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define('SDSC.component.community.member.MemberImageBox', {
	extend: 'Ext.Container',
	alias: 'widget.sdscMemberImageBox',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'SDSC.EnumMetadata',
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.MessageUtils',
		'SDSC.modelGen.community.member.MemberItemOTOModel'
	],

	publishes: { imageFile: 1 },

	config: {
		/**
		 * @cfg {String} memberImageId
		 */
		memberImageId: undefined,
		/**
		 * @cfg {SDSC.model.community.member.MemberItemModel}
		 */
		member: undefined,
		/**
		 * @cfg {String} imageType {@link SDSC.EnumMetadata.resource.ImageType.constants}
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.SMALL.name,
		/**
		 * @cfg {Number} imageSize
		 */
		imageSize: 128,
		/**
		 * @cfg {Boolean} allowImageDrop
		 */
		allowImageDrop: false,
		/**
		 * @cfg {String} hoverCls
		 */
		hoverCls: 'fa fa-circle fa-size-100px fa-color-green',
		/**
		 * @cfg {Object} allowedImageTypes
		 */
		allowedImageTypes: { jpeg: 1, jpg: 1, png: 1, gif: 1, ico: 1 },
		/**
		 * @cfg {File} imageFile
		 */
		imageFile: undefined,
		/**
		 * @cfg {Object} cropData crop data to use for image cropping (x, y, width, height)
		 */
		cropData: undefined
	},

	/**
	 * @private
	 */
	src: Ext.BLANK_IMAGE_URL,
	/**
	 * @private
	 */
	actualImgWidth: null,
	/**
	 * @private
	 */
	actualImgHeight: null,

	items: [{
		xtype: 'box',
		itemId: 'onlineIndicator',
		autoEl: 'i',
		hidden: true,
		cls: 'fa fa-circle',
		style: {
			position: 'absolute',
			left: '1%',
			top: '1%'
		}
	}, {
		xtype: 'container',
		itemId: 'contactButtonsContainer',
		layout: 'vbox',
		hidden: true,
		style: {
			position: 'absolute',
			top: '1%',
			right: '5%'
		},
		items: [{
			xtype: 'box',
			cls: 'fa fa-check-circle',
			style: { color: '#0f0' },
			autoEl: {
				tag: 'i',
				'data-qtip': SDSC.i18n.text.KEY57
			},
			listeners: {
				click: function (e) {
					var cmp = this.component.up('sdscMemberImageBox');
					e.stopPropagation();
					cmp.fireEvent('contactAccepted', cmp.getMember());
				},
				element: 'el'
			}
		}, {
			xtype: 'box',
			cls: 'fa fa-close',
			style: { color: '#f00' },
			autoEl: {
				tag: 'i',
				'data-qtip': SDSC.i18n.text.KEY56
			},
			listeners: {
				click: function (e) {
					var cmp = this.component.up('sdscMemberImageBox');
					e.stopPropagation();
					cmp.fireEvent('contactRefused', cmp.getMember());
				},
				element: 'el'
			}
		}]
	}],

	listeners: {
		afterrender: function (me) {

			var dropWindow = me.getEl().dom;

			dropWindow.addEventListener('dragenter', function (e) {
				e.preventDefault();
				if (me.getAllowImageDrop()) {
					// e.dataTransfer.dropEffect = 'none';
				}
			}, false);

			dropWindow.addEventListener('dragover', function (e) {
				e.preventDefault();
				if (me.getAllowImageDrop()) {
					me.addCls(me.getHoverCls());
				}
			});

			dropWindow.addEventListener('drop', function (e) {
				e.preventDefault();
				me.removeCls(me.getHoverCls());
				if (me.getAllowImageDrop()) {
					me.attachImage(e.dataTransfer.files[0]);
					me.publishState('imageFile', e.dataTransfer.files[0]);
				}
			}, false);


			dropWindow.addEventListener('dragleave', function () {
				me.removeCls(me.getHoverCls());
			}, false);
		}
	},

	attachImage: function (file) {

		var me = this, type, allowedTypes, msg;

		if (file) {

			allowedTypes = this.getAllowedImageTypes();

			if (allowedTypes[file.type && file.type.substring('image/'.length)]) {

				me.setLoading();

				var reader = new FileReader();
				reader.onload = function (e) {

					var img = new Image();
					img.onload = function () {
						me.updateSrc(me.src = img.src);
						me.actualImgWidth = img.width;
						me.actualImgHeight = img.height;
						me.fireEvent('imageReady', me, img);
						me.setLoading(false);
					};

					img.src = e.target.result;
				};

				reader.readAsDataURL(file);
			}
			else {
				msg = '';
				for (type in allowedTypes) {
					// The config will have been prototype chained by now -> we cannot perform loop filtering
					//noinspection JSUnfilteredForInLoop
					msg += msg.length ? (', ' + type) : type;
				}
				BC.utils.MessageUtils.showWarning(Ext.String.format(SDSC.i18n.text.KEY46, msg));
			}
		}
	},

	updateImageFile: function (file) {
		if (file) {
			this.attachImage(file);
		}
		else {
			this.actualImgHeight = this.actualImgWidth = null;
			this.updateMemberImageId(this.getMemberImageId());
		}
	},

	updateMember: function (member) {

		if (!this.getEl()) {
			this.on({ afterrender: this.updateMember.bind(this, member), single: true });
			return;
		}

		var mMemberItemOTOModel = SDSC.modelGen.community.member.MemberItemOTOModel.metadata,
			cMemberContactState = SDSC.EnumMetadata.community.MemberContactState.constants,
			onlineIndicator = this.down('#onlineIndicator'),
			opacity = 1,
			tip = undefined,
			memberContactState, memberImageId, online;

		if (member) {

			memberImageId = member.get(mMemberItemOTOModel.memberImageId.name);
			online = member.get(mMemberItemOTOModel.online.name);

			onlineIndicator.show();
			onlineIndicator.getEl().set({
				style: { color: online ? '#0f0' : '#f00' },
				'data-qtip': online ? SDSC.i18n.text.KEY52 : SDSC.i18n.text.KEY59
			});

			if (member.get(mMemberItemOTOModel.memberContact.name)) {

				memberContactState = member.get(mMemberItemOTOModel.memberContactState.name);

				if (memberContactState === cMemberContactState.OUTGOING_REQUEST.name) {
					opacity = 0.5;
					tip = SDSC.i18n.text.KEY63;
				}
				else if (memberContactState === cMemberContactState.INCOMING_REQUEST.name) {
					this.down('#contactButtonsContainer').show();
				}
			}
		}
		else {
			memberImageId = this.getMemberImageId();
			onlineIndicator.hide();
		}

		this.updateMemberImageId(memberImageId);
		this.setStyle({ opacity: opacity });
		this.getEl().set({ 'data-qtip': tip });
	},

	updateMemberImageId: function (memberImageId) {
		this.updateSrc(this.src = 'system/readImage.downmedia?imageType=' + this.getImageType() + '&imageId=' + (memberImageId || null));
	},

	updateImageSize: function (size) {
		if (!this.rendered) {
			this.on({ afterrender: this.updateImageSize.bind(this, size), single: true });
			return;
		}
		this.setSize(size, size);
		this.down('#onlineIndicator').getEl().setStyle('font-size', (size >> 3) + 'px');
		this.down('#contactButtonsContainer').items.each(function (item) {
			item.getEl().setStyle('font-size', (size >> 1) + 'px');
		});
	},

	updateSrc: function (src) {

		var style = {
			backgroundImage: 'url(' + (src || this.src) + ')',
			backgroundSize: '100% 100%',
			backgroundPosition: null
		};

		style.width = style.height = style.maxWidth = style.maxHeight = this.getImageSize() + 'px';
		this.setStyle(style);
	},

	updateCropData: function (cropData) {

		if (cropData) {
			var scale = this.getImageSize() / (cropData.width > cropData.height ? cropData.height : cropData.width);
			this.setStyle({
				backgroundSize: (this.actualImgWidth * scale >> 0) + 'px ' + (this.actualImgHeight * scale >> 0) + 'px',
				backgroundPosition: (-cropData.x * scale >> 0) + 'px ' + (-cropData.y * scale >> 0) + 'px'
			});
		}
		else {
			this.updateSrc();
		}
	}
});
