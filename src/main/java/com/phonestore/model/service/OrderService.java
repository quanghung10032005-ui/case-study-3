package com.phonestore.model.service;

import com.phonestore.model.entity.Order;
import com.phonestore.model.entity.OrderDetail;
import java.util.List;

/**
 * Interface Service dinh nghia cac nghiep vu dat hang, thanh toan (COD/QR) va quan ly don hang.
 * <p>
 * Nhiệm vụ: Kiem tra ton kho, tinh tong tien, khoi tao giao dich dat hang (transaction),
 * tra cuu lich su don hang cua khach va cap nhat trang thai don hang/thanh toan cho quan tri vien.
 * </p>
 */
public interface OrderService {

    /**
     * Xu ly nghiep vu dat hang trong giao dich (kiem tra ton kho, luu don hang, chi tiet don hang va tru ton kho).
     *
     * @param order   thong tin don hang (bao gom phuong thuc va trang thai thanh toan QR/COD)
     * @param details danh sach chi tiet san pham trong don hang
     * @return ma don hang duoc tao thanh cong, hoac {@code 0} neu that bai
     */
    int placeOrder(Order order, List<OrderDetail> details);

    /**
     * Lay danh sach toan bo don hang (phuc vu trang quan tri).
     *
     * @return danh sach {@link Order}
     */
    List<Order> getAllOrders();

    /**
     * Lay lich su don hang cua mot khach hang cu the.
     *
     * @param userId ma khach hang
     * @return danh sach {@link Order}
     */
    List<Order> getOrdersByUserId(int userId);

    /**
     * Lay thong tin chi tiet mot don hang theo ma dinh danh.
     *
     * @param orderId ma don hang
     * @return doi tuong {@link Order} hoac {@code null}
     */
    Order getOrderById(int orderId);

    /**
     * Lay danh sach chi tiet cac san pham cua mot don hang.
     *
     * @param orderId ma don hang
     * @return danh sach {@link OrderDetail}
     */
    List<OrderDetail> getOrderDetails(int orderId);

    /**
     * Cap nhat trang thai xu ly don hang.
     *
     * @param orderId     ma don hang
     * @param orderStatus trang thai don hang moi
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updateOrderStatus(int orderId, String orderStatus);

    /**
     * Cap nhat trang thai thanh toan (vi du: xac nhan da nhan tien chuyen khoan QR).
     *
     * @param orderId       ma don hang
     * @param paymentStatus trang thai thanh toan moi
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updatePaymentStatus(int orderId, String paymentStatus);
}
