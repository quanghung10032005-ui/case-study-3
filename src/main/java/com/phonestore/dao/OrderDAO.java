package com.phonestore.dao;

import com.phonestore.model.entity.Order;
import com.phonestore.model.entity.OrderDetail;
import java.util.List;

/**
 * Interface DAO dinh nghia cac thao tac truy cap du lieu JDBC thuan voi bang {@code orders} va {@code order_details}.
 * <p>
 * Nhiệm vụ: Ho tro tao don hang kem chi tiet va tru ton kho trong mot JDBC Transaction,
 * tra cuu lich su don hang, cap nhat trang thai don hang va trang thai thanh toan QR.
 * </p>
 */
public interface OrderDAO {

    /**
     * Tao moi don hang, luu danh sach chi tiet don hang va tru ton kho san pham trong mot JDBC Transaction.
     *
     * @param order   thong tin chung cua don hang (bao gom {@code paymentMethod} va {@code paymentStatus})
     * @param details danh sach chi tiet san pham cua don hang
     * @return ma don hang vua tao (hoac {@code 0} neu giao dich that bai va bi rollback)
     */
    int createOrderWithTransaction(Order order, List<OrderDetail> details);

    /**
     * Lay danh sach toan bo don hang trong he thong (phuc vu trang quan tri).
     *
     * @return danh sach {@link Order}
     */
    List<Order> findAll();

    /**
     * Lay danh sach don hang thuoc ve mot khach hang cu the.
     *
     * @param userId ma khach hang
     * @return danh sach {@link Order} cua khach hang
     */
    List<Order> findByUserId(int userId);

    /**
     * Tim kiem thong tin don hang theo ma don hang.
     *
     * @param orderId ma don hang
     * @return doi tuong {@link Order} neu ton tai, nguoc lai {@code null}
     */
    Order findById(int orderId);

    /**
     * Lay danh sach chi tiet cac san pham thuoc mot don hang.
     *
     * @param orderId ma don hang
     * @return danh sach {@link OrderDetail}
     */
    List<OrderDetail> findDetailsByOrderId(int orderId);

    /**
     * Cap nhat trang thai xu ly cua don hang (vi du: PENDING, CONFIRMED, SHIPPING, COMPLETED, CANCELLED).
     *
     * @param orderId     ma don hang
     * @param orderStatus trang thai don hang moi
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updateOrderStatus(int orderId, String orderStatus);

    /**
     * Cap nhat trang thai thanh toan cua don hang (ho tro xac nhan thanh toan QR: UNPAID, PENDING_QR, PAID, REFUNDED).
     *
     * @param orderId       ma don hang
     * @param paymentStatus trang thai thanh toan moi
     * @return {@code true} neu cap nhat thanh cong, nguoc lai {@code false}
     */
    boolean updatePaymentStatus(int orderId, String paymentStatus);
}
